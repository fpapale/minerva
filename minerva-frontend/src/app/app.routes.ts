import { Routes } from '@angular/router';
import { CockpitComponent } from './pages/cockpit/cockpit.component';
import { PatientDetailComponent } from './pages/patient-detail/patient-detail.component';
import { PathwayEditorComponent } from './pages/pathway-editor/pathway-editor.component';
import { DevicesComponent } from './pages/devices/devices.component';
import { AnalyticsComponent } from './pages/analytics/analytics.component';
import { SecurityLogsComponent } from './pages/security-logs/security-logs.component';

export const routes: Routes = [
  { path: 'cockpit', component: CockpitComponent },
  { path: 'patient-detail', component: PatientDetailComponent },
  { path: 'pathway-editor', component: PathwayEditorComponent },
  { path: 'devices', component: DevicesComponent },
  { path: 'analytics', component: AnalyticsComponent },
  { path: 'security-logs', component: SecurityLogsComponent },
  { path: '', redirectTo: 'cockpit', pathMatch: 'full' }
];

