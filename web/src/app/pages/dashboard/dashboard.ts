
import { Component, output, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { IncidenciasService } from '../../services/incidencias';
import { Incidencia } from '../../models/incidencia';
import { ComentariosService } from '../../services/comentarios';
import { Comentario } from '../../models/comentario';
import { ActividadesService } from '../../services/actividades';
import { Actividad } from '../../models/actividad';
import { AgentesService } from '../../services/agentes';
import { Agente } from '../../models/agente';


@Component({
  imports: [FormsModule],
  selector: 'app-dashboard',
  styleUrl: './dashboard.css',
  templateUrl: './dashboard.html',
})
export class Dashboard implements OnInit {
  
agentes: Agente[] = [];
  actividades: Actividad[] = [];
  comentarios: Comentario[] = [];
  nuevoComentario = '';
  // Se ejecuta automáticamente al inicializar el componente.
ngOnInit(): void {

  // Cargamos los agentes activos disponibles.
  this.agentes = this.agentesService.obtenerActivos();

}
  incidencias: Incidencia[] = [];
    incidenciaSeleccionada: Incidencia | null = null;

  verDetalle(id: number): void {
    this.incidenciaSeleccionada =
      this.incidencias.find(incidencia => incidencia.id === id) ?? null;
    this.cargarComentarios(id);
    this.cargarActividades(id);
  }

  volverAlListado(): void {
    this.incidenciaSeleccionada = null;
  }

  constructor(
    private incidenciasService: IncidenciasService, 
    private comentariosService: ComentariosService,
    private actividadesService: ActividadesService,
    private agentesService: AgentesService
  ) {
    this.incidencias = this.incidenciasService.obtenerTodas();
  }
  cargarComentarios(incidenciaId: number): void {
  this.comentarios = this.comentariosService.obtenerPorIncidencia(incidenciaId);
  }
  contarPorEstado(estado: string): number {
  return this.incidencias.filter(
    incidencia => incidencia.estado === estado
  ).length;
  }
  logoutEvent = output<void>();
  logout(): void {
    this.logoutEvent.emit();
  }
 
busqueda = '';


estadoSeleccionado = 'Todas';

incidenciasFiltradas() {
  const texto = this.busqueda.trim().toLowerCase();

  const prioridades: Record<string, number> = {
    Alta: 1,
    Media: 2,
    Baja: 3,
  };

  return this.incidencias
    .filter(incidencia => {
      const coincideTexto =
        incidencia.titulo.toLowerCase().includes(texto) ||
        incidencia.ubicacion.toLowerCase().includes(texto);

      const coincideEstado =
        this.estadoSeleccionado === 'Todas' ||
        incidencia.estado === this.estadoSeleccionado;

      return coincideTexto && coincideEstado;
    })
    .sort(
      (a, b) =>
        prioridades[a.prioridad] - prioridades[b.prioridad]
    );
}
// Asigna un agente a una incidencia y registra el cambio en el historial.
asignarAgente(incidenciaId: number, agenteId: number | null): void {

  // Buscamos la incidencia para conocer su asignación anterior.
  const incidencia = this.incidencias.find(
    incidencia => incidencia.id === incidenciaId
  );

  // Comprobamos que la incidencia existe y que la asignación ha cambiado.
  if (!incidencia || incidencia.agenteId === agenteId) {
    return;
  }

  // Obtenemos el nombre del agente anterior.
  const agenteAnterior = this.agentes.find(
    agente => agente.id === incidencia.agenteId
  );

  // Obtenemos el nombre del nuevo agente.
  const nuevoAgente = this.agentes.find(
    agente => agente.id === agenteId
  );

  // Actualizamos la asignación en el servicio de incidencias.
  this.incidenciasService.asignarAgente(incidenciaId, agenteId);

  // Registramos el cambio en el historial de actividad.
  this.actividadesService.registrar({
    id: Date.now(),
    incidenciaId: incidenciaId,
    tipo: 'Asignacion',
    descripcion: agenteId === null
      ? `Se ha retirado la asignación de ${agenteAnterior?.nombre ?? 'el agente anterior'}.`
      : agenteAnterior
        ? `La asignación ha cambiado de ${agenteAnterior.nombre} a ${nuevoAgente?.nombre ?? 'un agente'}.`
        : `Se ha asignado la incidencia a ${nuevoAgente?.nombre ?? 'un agente'}.`,
    autor: 'Administrador',
    rol: 'Administrador',
    fecha: new Date().toLocaleDateString('es-ES')
  });

  // Actualizamos el historial si estamos viendo esta incidencia.
  if (this.incidenciaSeleccionada?.id === incidenciaId) {
    this.cargarActividades(incidenciaId);
  }
  }
  
  convertirAgenteId(valor: string): number | null {
    return valor === '' ? null : Number(valor);
  }




cambiarEstado(id: number, nuevoEstado: string): void {
  const estadosValidos = [
    'Pendiente',
    'En revisión',
    'Resuelta',
  ] as const;

  if (!estadosValidos.includes(
    nuevoEstado as typeof estadosValidos[number]
  )) {
    return;
  }

  const incidencia = this.incidencias.find(
    item => item.id === id
  );

  if (!incidencia || incidencia.estado === nuevoEstado) {
    return;
  }

  const estadoAnterior = incidencia.estado;

  this.incidenciasService.cambiarEstado(
    id,
    nuevoEstado as typeof estadosValidos[number]
  );

  this.actividadesService.registrar({
    id: Date.now(),
    incidenciaId: id,
    tipo: 'Cambio de estado',
    descripcion: `El estado ha cambiado de ${estadoAnterior} a ${nuevoEstado}.`,
    autor: 'Administrador',
    rol: 'Administrador',
    fecha: new Date().toLocaleDateString('es-ES')
  });

  if (this.incidenciaSeleccionada?.id === id) {
    this.cargarActividades(id);
  }
}


cambiarPrioridad(id: number, nuevaPrioridad: string): void {
  const prioridadesValidas = ['Alta', 'Media', 'Baja'] as const;

  if (!prioridadesValidas.includes(
    nuevaPrioridad as typeof prioridadesValidas[number]
  )) {
    return;
  }

  const incidencia = this.incidencias.find(
    item => item.id === id
  );

  if (!incidencia || incidencia.prioridad === nuevaPrioridad) {
    return;
  }

  const prioridadAnterior = incidencia.prioridad;

  this.incidenciasService.cambiarPrioridad(
    id,
    nuevaPrioridad as typeof prioridadesValidas[number]
  );

  this.actividadesService.registrar({
    id: Date.now(),
    incidenciaId: id,
    tipo: 'Cambio de prioridad',
    descripcion: `La prioridad ha cambiado de ${prioridadAnterior} a ${nuevaPrioridad}.`,
    autor: 'Administrador',
    rol: 'Administrador',
    fecha: new Date().toLocaleDateString('es-ES')
  });

  if (this.incidenciaSeleccionada?.id === id) {
    this.cargarActividades(id);
  }
}

agregarComentario(): void {
  if (!this.incidenciaSeleccionada) {
    return;
  }

  const texto = this.nuevoComentario.trim();

  if (!texto) {
    return;
  }

  const comentario: Comentario = {
    id: Date.now(),
    incidenciaId: this.incidenciaSeleccionada.id,
    autor: 'Administrador',
    rol: 'Administrador',
    texto: texto,
    fecha: new Date().toLocaleDateString('es-ES')
  };

  this.comentariosService.añadir(comentario);
  this.actividadesService.registrar({
  id: Date.now() + 1,
  incidenciaId: this.incidenciaSeleccionada.id,
  tipo: 'Comentario',
  descripcion: 'Se ha añadido un nuevo comentario interno.',
  autor: 'Administrador',
  rol: 'Administrador',
  fecha: new Date().toLocaleDateString('es-ES')
});

  this.cargarComentarios(this.incidenciaSeleccionada.id);
  this.cargarActividades(this.incidenciaSeleccionada.id);

  this.nuevoComentario = '';
}
cargarActividades(incidenciaId: number): void {
  this.actividades = this.actividadesService.obtenerPorIncidencia(incidenciaId);
}
}
