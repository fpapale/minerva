import { Component, OnInit } from '@angular/core';
import { MinervaService } from '../../services/minerva.service';

@Component({
  selector: 'app-cockpit',
  imports: [],
  templateUrl: './cockpit.component.html'
})
export class CockpitComponent implements OnInit {
  protected activeWounds = 142;
  protected pendingAlerts = 12;
  protected activeTenant = 'default';

  constructor(private minervaService: MinervaService) {}

  ngOnInit() {
    this.minervaService.getCockpitStatus().subscribe({
      next: (data: any) => {
        this.activeTenant = data.activeTenant || 'default';
      },
      error: (err) => console.error('Error fetching cockpit status', err)
    });
  }
}
