import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { StudentInput, StudentService, subjects } from './student.service';



function emptyStudent(): StudentInput {
  return {
    rollNumber: 0, studentName: '', javaMarks: 0, pythonMarks: 0,
    sqlMarks: 0, htmlMarks: 0, cssMarks: 0, verified: false
  };
}

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  readonly service = inject(StudentService);
  readonly subjects = subjects;
  readonly sections = [
    { id: 'dashboard', label: 'Dashboard' },
    { id: 'registration', label: 'Add Student' },
    { id: 'search', label: 'Search Student' },
    { id: 'records', label: 'Student Records' },
    { id: 'rankings', label: 'Student Rankings' }
  ];
  menuQuery = '';
  menuOpen = false;

  get matchingSections() {
    const query = this.menuQuery.trim().toLowerCase();
    return this.sections.filter(section => section.label.toLowerCase().includes(query));
  }

  goTo(id: string): void {
    this.menuQuery = '';
    this.menuOpen = false;
    document.getElementById(id)?.scrollIntoView({ behavior: 'smooth', block: 'start' });
  }
  form: StudentInput = emptyStudent();
  edit: StudentInput | null = null;
  searchRoll: number | null = null;
  searchedRoll: number | null = null;
  message = '';
  error = '';

  clearForm(): void {
    this.form = emptyStudent();
    this.error = '';
    this.message = '';
  }

  private valid(input: StudentInput): boolean {
    return Number.isInteger(input.rollNumber) && input.rollNumber > 0 &&
      input.studentName.trim().length > 0 &&
      this.subjects.every(s => Number.isInteger(input[s.key]) && input[s.key] >= 0 && input[s.key] <= 100);
  }

  private perform(action: () => void, success: string): boolean {
    this.error = '';
    this.message = '';
    try {
      action();
      this.message = success;
      return true;
    } catch (e) {
      this.error = e instanceof Error ? e.message : 'Unable to save student records.';
      return false;
    }
  }

  addStudent(): void {
    this.message = '';
    this.error = '';
    if (!this.valid(this.form)) {
      this.error = 'Enter a positive roll number, a name and integer marks from 0 to 100.';
      return;
    }
    const input = { ...this.form, studentName: this.form.studentName.trim() };
    if (this.perform(() => this.service.add(input), 'Student added successfully.')) {
      this.form = emptyStudent();
    }
  }

  search(): void {
    this.message = '';
    this.error = '';
    if (this.searchRoll === null || !Number.isInteger(this.searchRoll) || this.searchRoll < 1) {
      this.error = 'Enter a valid roll number.';
      return;
    }
    const student = this.service.find(this.searchRoll);
    this.searchedRoll = student ? student.rollNumber : null;
    this.message = student ? `Student found: ${student.studentName} (Roll Number: ${student.rollNumber}).` : 'Student not found.';
  }

  clearSearch(): void {
    this.searchRoll = null;
    this.searchedRoll = null;
    this.message = '';
    this.error = '';
  }

  openEdit(roll: number): void {
    const student = this.service.find(roll);
    if (!student) return;
    this.edit = { ...student };
    this.message = '';
    this.error = '';
    setTimeout(() => this.goTo('edit-marks'), 0);
  }

  saveEdit(): void {
    if (!this.edit) return;
    if (!this.valid(this.edit)) {
      this.error = 'All marks must be integers between 0 and 100.';
      return;
    }
    const input = { ...this.edit };
    if (this.perform(() => this.service.updateMarks(input), 'Student marks updated successfully.')) {
      this.edit = null;
    }
  }

  toggle(roll: number): void {
    this.perform(() => this.service.toggleVerification(roll), 'Verification status updated.');
  }

  remove(roll: number): void {
    if (!confirm('Are you sure you want to delete this student?')) return;
    if (this.perform(() => this.service.delete(roll), 'Student deleted successfully.')) {
      if (this.edit?.rollNumber === roll) this.edit = null;
      if (this.searchedRoll === roll) this.searchedRoll = null;
    }
  }
}
