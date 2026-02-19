import { Component, OnInit } from '@angular/core';
import { UserService } from '../user.service';

@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  styleUrls: ['./user.component.css']
})
export class UserComponent implements OnInit {

  users: any[] = [];
  user = { name: '', email: '', role: '' };

  constructor(private service: UserService) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers() {
    this.service.getAll().subscribe((data: any[]) => this.users = data);
  }

  save() {
    this.service.create(this.user).subscribe(() => {
      this.loadUsers();
      this.user = { name: '', email: '', role: '' };
    });
  }

  delete(id: number) {
    this.service.delete(id).subscribe(() => this.loadUsers());
  }
}
