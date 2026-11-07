
import { Injectable } from '@angular/core';
import { Incidencia } from '../models/incidencia';

@Injectable({
  providedIn: 'root',
})
export class IncidenciasService {
  private incidencias: Incidencia[] = [
    {
      id: 1,
      titulo: 'Farola fundida',
      categoria: 'Alumbrado',
      ubicacion: 'Calle Mayor, 12',
      fecha: '25/10/2026',
      prioridad: 'Media',
      estado: 'Pendiente',
      descripcion: 'La farola de la calle Mayor, número 12, está fundida y no ilumina la zona. Se requiere reemplazo de la bombilla o reparación del sistema eléctrico.',
      agenteId: null
    },
    {
      id: 2,
      titulo: 'Bache en la calzada',
      categoria: 'Vía pública',
      ubicacion: 'Avenida del Parque, 8',
      fecha: '25/10/2026',
      prioridad: 'Alta',
      estado: 'En revisión',
      descripcion: 'Hay un bache significativo en la avenida del Parque, número 8, que representa un riesgo para los peatones y ciclistas.',
      agenteId: null
    },
    {
      id: 3,
      titulo: 'Contenedor desbordado',
      categoria: 'Limpieza',
      ubicacion: 'Plaza Central',
      fecha: '24/10/2026',
      prioridad: 'Baja',
      estado: 'Resuelta',
      descripcion: 'El contenedor de basura en la plaza central está desbordado y necesita ser vaciado urgentemente.',
      agenteId: null
    },
  ];

  obtenerTodas(): Incidencia[] {
    return this.incidencias;
  }

  cambiarEstado(
    id: number,
    nuevoEstado: Incidencia['estado'],
  ): void {
    const incidencia = this.incidencias.find(
      item => item.id === id,
    );

    if (incidencia) {
      incidencia.estado = nuevoEstado;
    }
  }
  cambiarPrioridad(
    id: number,
    nuevaPrioridad: Incidencia['prioridad'],
  ): void {
    const incidencia = this.incidencias.find(
      item => item.id === id,
    );

    if (incidencia) {
      incidencia.prioridad = nuevaPrioridad;
    }
  }
  asignarAgente(incidenciaID: number, agenteId: number | null): void {
    const incidencia = this.incidencias.find(
      incidencia => incidencia.id === incidenciaID
    );

    if (incidencia) {
      incidencia.agenteId = agenteId;
    }
  }
}
