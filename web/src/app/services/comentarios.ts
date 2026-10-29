
import { Injectable } from '@angular/core';
import { Comentario } from '../models/comentario';

@Injectable({
  providedIn: 'root'
})
export class ComentariosService {

  private comentarios: Comentario[] = [
    {
      id: 1,
      incidenciaId: 1,
      autor: 'Administrador',
      rol: 'Administrador',
      texto: 'Se ha avisado al departamento de alumbrado.',
      fecha: '29/10/2026'
    },
    {
      id: 2,
      incidenciaId: 1,
      autor: 'Carlos García',
      rol: 'Agente',
      texto: 'Revisaré la farola durante la próxima jornada.',
      fecha: '29/10/2026'
    }
  ];

  obtenerPorIncidencia(incidenciaId: number): Comentario[] {
    return this.comentarios.filter(
      comentario => comentario.incidenciaId === incidenciaId
    );
  }

  añadir(comentario: Comentario): void {
    this.comentarios.push(comentario);
  }
}
