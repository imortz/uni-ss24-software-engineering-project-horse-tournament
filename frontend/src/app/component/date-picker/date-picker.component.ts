import {Component, EventEmitter, Input, Output} from '@angular/core';
import {provideNativeDateAdapter} from '@angular/material/core';
import {
  DateRange,
  ExtractDateTypeFromSelection,
  MatDatepickerInputEvent,
  MatDatepickerModule
} from '@angular/material/datepicker';
import {MatFormFieldModule} from '@angular/material/form-field';
import {FormsModule} from "@angular/forms";

/** @title Basic date range picker */
@Component({
  selector: 'date-range-picker',
  templateUrl: 'date-range-picker.html',
  standalone: true,
  imports: [MatFormFieldModule, MatDatepickerModule, FormsModule],
  providers: [provideNativeDateAdapter()],
})
export class DateRangePicker{
  @Input() startDate : string | null = null;
  @Output() startDateChange = new EventEmitter<string | null>();
  @Input() endDate : string | null = null;
  @Output() endDateChange = new EventEmitter<string | null>();

}
