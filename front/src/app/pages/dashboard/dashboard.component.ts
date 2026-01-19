import {
  Component,
  OnInit,
  ViewChild,
  ElementRef
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { EstatisticasService } from '../../services/estatisticas.service';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {

  carregando = true;

  porEstado: Record<string, number> = {};
  imcPorFaixa: Record<string, number> = {};
  percentualObesos: Record<string, number> = {};
  mediaIdadePorTipoSanguineo: Record<string, number> = {};
  doadoresPorTipoReceptor: Record<string, number> = {};

  arquivo!: File;

  @ViewChild('doadoresChart') doadoresChart!: ElementRef<HTMLCanvasElement>;
  chart!: Chart;

  constructor(
    private service: EstatisticasService,
    private http: HttpClient
  ) {}

  ngOnInit(): void {
    this.carregarEstatisticas();
  }

  carregarEstatisticas(): void {
    this.carregando = true;

    this.service.buscarEstatisticas().subscribe({
      next: res => {
        this.porEstado = res.porEstado ?? {};
        this.imcPorFaixa = res.imcPorFaixa ?? {};
        this.percentualObesos = res.percentualObesos ?? {};
        this.mediaIdadePorTipoSanguineo = res.mediaIdadePorTipoSanguineo ?? {};
        this.doadoresPorTipoReceptor = res.doadoresPorTipoReceptor ?? {};
        this.carregando = false;

        setTimeout(() => this.renderChart());
      },
      error: err => {
        console.error(err);
        this.carregando = false;
      }
    });
  }

  onFileSelected(event: any): void {
    this.arquivo = event.target.files[0];
  }

  importarJson(): void {
    if (!this.arquivo) {
      alert('Selecione um arquivo JSON');
      return;
    }

    const formData = new FormData();
    formData.append('file', this.arquivo);

    this.carregando = true;

    this.http.post(
      'http://localhost:8080/api/importacao',
      formData,
      { responseType: 'text' }
    ).subscribe({
      next: () => {
        alert('Importação realizada com sucesso');
        this.carregarEstatisticas();
      },
      error: err => {
        console.error(err);
        alert('Erro ao importar JSON');
        this.carregando = false;
      }
    });
  }


  renderChart(): void {
    if (!this.doadoresChart) return;

    if (this.chart) {
      this.chart.destroy();
    }

    this.chart = new Chart(this.doadoresChart.nativeElement, {
      type: 'bar',
      data: {
        labels: Object.keys(this.doadoresPorTipoReceptor),
        datasets: [{
          label: 'Possíveis Doadores',
          data: Object.values(this.doadoresPorTipoReceptor),
          backgroundColor: '#4CAF50'
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false
      }
    });
  }
}