import { Injectable, computed, signal } from '@angular/core';

export const subjects = [
  { key: 'javaMarks', label: 'Java' },
  { key: 'pythonMarks', label: 'Python' },
  { key: 'sqlMarks', label: 'SQL' },
  { key: 'htmlMarks', label: 'HTML' },
  { key: 'cssMarks', label: 'CSS' }
] as const;

export interface StudentInput {
  rollNumber: number;
  studentName: string;
  javaMarks: number;
  pythonMarks: number;
  sqlMarks: number;
  htmlMarks: number;
  cssMarks: number;
  verified: boolean;
}

export interface Student extends StudentInput {
  total: number;
  percentage: number;
  result: 'Passed' | 'Failed';
  rank: number | '-';
}

const STORAGE_KEY = 'studentManagementSystemStudents';

function calculate(input: StudentInput): Student {
  const total = subjects.reduce((sum, subject) => sum + input[subject.key], 0);
  const passed = subjects.every(subject => input[subject.key] >= 35);
  return { ...input, total, percentage: total / 5, result: passed ? 'Passed' : 'Failed', rank: '-' };
}

function rankStudents(records: StudentInput[]): Student[] {
  const calculated = records.map(calculate);
  const eligible = calculated.filter(s => s.verified && s.result === 'Passed')
    .sort((a, b) => b.total - a.total);
  let rank = 0;
  eligible.forEach((student, index) => {
    if (index === 0 || student.total !== eligible[index - 1].total) rank = index + 1;
    student.rank = rank;
  });
  return calculated;
}

@Injectable({ providedIn: 'root' })
export class StudentService {
  private readonly records = signal<Student[]>(this.load());
  readonly students = this.records.asReadonly();
  readonly rankings = computed(() => this.students().filter(s => s.rank !== '-').sort((a, b) => Number(a.rank) - Number(b.rank)));
  readonly total = computed(() => this.students().length);
  readonly passed = computed(() => this.students().filter(s => s.result === 'Passed').length);
  readonly failed = computed(() => this.students().filter(s => s.result === 'Failed').length);
  readonly verified = computed(() => this.students().filter(s => s.verified).length);

  private load(): Student[] {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      const data: unknown = raw ? JSON.parse(raw) : [];
      if (!Array.isArray(data)) return [];
      return rankStudents(data.filter((s): s is StudentInput =>
        s && Number.isInteger(s.rollNumber) && s.rollNumber > 0 &&
        typeof s.studentName === 'string' && typeof s.verified === 'boolean' &&
        subjects.every(k => Number.isInteger(s[k.key]) && s[k.key] >= 0 && s[k.key] <= 100)
      ));
    } catch {
      return [];
    }
  }

  private save(records: StudentInput[]): void {
    const ranked = rankStudents(records);
    localStorage.setItem(STORAGE_KEY, JSON.stringify(ranked));
    this.records.set(ranked);
  }

  find(roll: number): Student | undefined {
    return this.students().find(s => s.rollNumber === roll);
  }

  add(input: StudentInput): void {
    if (this.find(input.rollNumber)) throw new Error('This roll number already exists.');
    this.save([...this.students(), input]);
  }

  updateMarks(input: StudentInput): void {
    this.save(this.students().map(s => s.rollNumber === input.rollNumber ? input : s));
  }

  toggleVerification(roll: number): void {
    this.save(this.students().map(s => s.rollNumber === roll ? { ...s, verified: !s.verified } : s));
  }

  delete(roll: number): void {
    this.save(this.students().filter(s => s.rollNumber !== roll));
  }
}
