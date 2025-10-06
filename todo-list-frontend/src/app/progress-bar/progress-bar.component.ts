import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-progress-bar',
  template: '',
  styleUrls: ['progress-bar.component.scss'],
  host: { '[class.show]': 'show' } 
})
export class ProgressBarComponent {
  @Input() show = false;
}
