import { Component } from '@angular/core';
import { Todo, TodoService } from "./todo.service";
import { BehaviorSubject, Observable, combineLatest } from "rxjs";
import { finalize, map, startWith, retry } from "rxjs/operators";

@Component({
  selector: 'app-root',
  template: `
    <div class="title">
      <h1>A list of TODOs</h1>
    </div>
    <div class="list">
      <label for="search">Search...</label>
      <input id="search" type="text" (input)="onSearch($event)">
      <app-progress-bar [show]="isLoading"></app-progress-bar>

      <app-todo-item
        *ngFor="let todo of filtered$ | async; trackBy: trackById"
        [item]="todo"
        (click)="onRemove(todo)">
      </app-todo-item>
    </div>
  `,
  styleUrls: ['app.component.scss']
})
export class AppComponent {
  isLoading = false;

  private all$ = new BehaviorSubject<Todo[]>([]);
  private search$ = new BehaviorSubject<string>('');
  private deleting = new Set<number>(); // guard: avoid duplicate deletes

  filtered$: Observable<Todo[]> = combineLatest([
    this.all$,
    this.search$.pipe(startWith(''))
  ]).pipe(
    map(([todos, q]) => {
      const t = (q || '').toLowerCase().trim();
      return t ? todos.filter(x => (x.task || '').toLowerCase().includes(t)) : todos;
    })
  );

  constructor(private todoService: TodoService) {
    this.fetchTodos();
  }

  fetchTodos() {
    this.isLoading = true;
    this.todoService.getAll()
      .pipe(finalize(() => this.isLoading = false))
      .subscribe({
        next: items => this.all$.next(items || []),
        error: () => alert('Loading failed')
      });
  }

  onSearch(event: Event) {
    const value = (event.target as HTMLInputElement).value;
    this.search$.next(value);
  }

  trackById = (_: number, t: Todo) => Number(t.id);

  onRemove(t: Todo) {
    if (!t || t.id == null) return;
    const id = Number(t.id);             

    if (this.deleting.has(id)) return;     
    this.deleting.add(id);

    const prev = this.all$.value;
    this.all$.next(prev.filter(x => Number(x.id) !== id)); 

    this.todoService.remove(id).pipe(retry(2)).subscribe({
      next: () => this.deleting.delete(id),
      error: () => {
        this.all$.next(prev);              
        this.deleting.delete(id);
        alert('Delete failed, please try again.');
      }
    });
  }
}
