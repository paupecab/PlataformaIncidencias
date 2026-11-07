
export interface Incidencia {
  id: number;
  titulo: string;
  descripcion: string;
  categoria: string;
  ubicacion: string;
  fecha: string;
  prioridad: 'Alta' | 'Media' | 'Baja';
  estado: 'Pendiente' | 'En revisión' | 'Resuelta';
  // Agente asignado a la incidencia, puede ser null si no hay agente asignado.
  agenteId: number | null; 
}
