import { Injectable, SecurityContext } from '@angular/core';
import { DomSanitizer, SafeHtml } from '@angular/platform-browser';

@Injectable({
  providedIn: 'root'
})
export class ErrorFormatterService {

  constructor(private domSanitizer: DomSanitizer) { }

  /**
   * Formats the error into a user-friendly message.
   * @param {any} error - The error object to be formatted.
   * @returns {string} A formatted error message.
   */
  format(error: any): string {
    let message: string = this.domSanitizer.sanitize(SecurityContext.HTML, error.error.message) ?? '';

    // Check if error has additional errors
    if (!!error.error.errors) {
      message += ':<ul>';
      // Loop through additional errors
      for (const e of error.error.errors) {
        /* Use Angular's DomSanitizer to strip dangerous parts out of the HTML
         * before putting it into the error message.
         * Toastr already does this, but it can't hurt to do here too,
         * in case the library every fails to do it.
         */
        const sanitizedError = this.domSanitizer.sanitize(SecurityContext.HTML, e);
        message += `<li>${sanitizedError}</li>`;
      }
      message += '</ul>';
    } else {
      message += '.';
    }
    return message;
  }
}
