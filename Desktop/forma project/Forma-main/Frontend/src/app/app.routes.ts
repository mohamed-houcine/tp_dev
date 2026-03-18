// src/app/app.routes.ts
import { Routes } from '@angular/router';
import { AuthGuard }  from './core/guards/auth.guard';
import { GuestGuard } from './core/guards/guest.guard';
import { LoginComponent }                      from './features/auth/components/login/login';
import { RegisterComponent }                   from './features/auth/components/register/register';
import { EmailVerificationComponent }          from './features/auth/components/email-verification/email-verification';
import { EmailVerificationRequiredComponent }  from './features/auth/components/email-verification-required/email-verification-required';
import { Home } from './features/home/home';

export const routes: Routes = [

  // ── Root redirect ──────────────────────────────────────
  // Logged-in + verified  → /home   (handled by GuestGuard on /login)
  // Not logged in         → /login
  { path: '', redirectTo: 'login', pathMatch: 'full' },

  // ── Guest-only routes (redirect away if already logged in) ──
  { path: 'login',    component: LoginComponent,    canActivate: [GuestGuard] },
  { path: 'register', component: RegisterComponent, canActivate: [GuestGuard] },

  // ── Email verification (public — no token needed) ──────
  // Anyone with the link in their email can land here
  { path: 'verify-email', component: EmailVerificationComponent },

  // ── Verify-required (logged in but not yet verified) ───
  // AuthGuard would normally block, so this sits outside it
  { path: 'verify-email-required', component: EmailVerificationRequiredComponent },

  // ── Protected routes (must be logged in + verified) ────
  { path: 'home', component: Home, canActivate: [AuthGuard] },

  // ── Wildcard ───────────────────────────────────────────
  { path: '**', redirectTo: 'login' }
];