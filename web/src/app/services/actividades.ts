
import { Injectable } from '@angular/core';
import { Actividad } from '../models/actividad';

@Injectable({
  providedIn: 'root'
})
export class ActividadesService {

  private actividades: Actividad[] = [
    {
      id: 1,
      incidenciaId: 1,
      tipo: 'Creacion',
      descripcion: 'Se ha registrado una nueva incidencia.',
      autor: 'Ciudadano',
      rol: 'Ciudadano',
      fecha: '25/10/2026'
    },
    {
      id: 2,
      incidenciaId: 1,
      tipo: 'Cambio de estado',
      descripcion: 'El estado ha cambiado a Pendiente.',
      autor: 'Administrador',
      rol: 'Administrador',
      fecha: '25/10/2026'
    },
    {
      id: 3,
      incidenciaId: 1,
      tipo: 'Comentario',
      descripcion: 'Se ha añadido un comentario interno.',
      autor: 'Carlos García',
      rol: 'Agente',
      fecha: '29/10/2026'
    }
  ];

  obtenerPorIncidencia(incidenciaId: number): Actividad[] {
    return this.actividades
      .filter(actividad => actividad.incidenciaId === incidenciaId)
      .sort((a, b) => a.id - b.id);
  }

  registrar(actividad: Actividad): void {
    this.actividades.push(actividad);
  }
}
