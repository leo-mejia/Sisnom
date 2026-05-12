import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { 
  getEmployees, 
  updateEmployeeStatus, 
  getPendingRequests, 
  updateRequestStatus,
  getNominaReport,
  getAsistenciaReport,
  getDepartamentosReport,
  getSummaryReport,
  getPeriodos,
  createNominaPeriod,
  processNomina,
  getNominaByPeriod,
  closeNominaPeriod,
  downloadDesprendible
} from '../services/api';

const AdminDashboard = () => {
  const { logout: authLogout } = useAuth();
  const [activeSection, setActiveSection] = useState('dashboard');
  const [employees, setEmployees] = useState([]);
  const [pendingRequests, setPendingRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [nominaReport, setNominaReport] = useState(null);
  const [asistenciaReport, setAsistenciaReport] = useState(null);
  const [departamentosReport, setDepartamentosReport] = useState(null);
  const [summaryReport, setSummaryReport] = useState(null);
  const [reportLoading, setReportLoading] = useState(false);
  
  // Modal states
  const [showFAQ, setShowFAQ] = useState(false);
  const [showDocs, setShowDocs] = useState(false);
  const [showContact, setShowContact] = useState(false);
  const [showCompanyConfig, setShowCompanyConfig] = useState(false);
  const [showRoles, setShowRoles] = useState(false);
  const [showAudit, setShowAudit] = useState(false);
  const [showBackups, setShowBackups] = useState(false);
  const [companyForm, setCompanyForm] = useState({ nombre: 'Mi Empresa', nit: '', direccion: '', telefono: '', email: '' });
  const [selectedFaq, setSelectedFaq] = useState(null);
  
  // Nomina period management state
  const [periodos, setPeriodos] = useState([]);
  const [selectedPeriodo, setSelectedPeriodo] = useState(null);
  const [nominaDetalles, setNominaDetalles] = useState(null);
  const [showCreatePeriodo, setShowCreatePeriodo] = useState(false);
  const [showProcessNomina, setShowProcessNomina] = useState(false);
  const [periodoForm, setPeriodoForm] = useState({ periodo_inicio: '', periodo_fin: '' });

  useEffect(() => {
    loadData();
    loadPeriodos();
  }, []);

  const loadData = async () => {
    try {
      const [empData, reqData] = await Promise.all([
        getEmployees(),
        getPendingRequests()
      ]);
      setEmployees(empData || []);
      setPendingRequests(reqData || []);
    } catch (error) {
      console.error('Error loading data:', error);
} finally {
      setLoading(false);
    }
  };

const loadPeriodos = async () => {
    try {
      const response = await getPeriodos();
      if (response && response.data) {
        setPeriodos(response.data);
      } else if (Array.isArray(response)) {
        setPeriodos(response);
      } else {
        setPeriodos([]);
      }
    } catch (error) {
      console.error('Error loading periodos:', error);
      setPeriodos([]);
    }
  };

  const handleCreatePeriodo = async (e) => {
    e.preventDefault();
    try {
      const formData = {
        periodo_inicio: periodoForm.periodo_inicio,
        periodo_fin: periodoForm.periodo_fin
      };
      await createNominaPeriod(formData);
      setShowCreatePeriodo(false);
      setPeriodoForm({ periodo_inicio: '', periodo_fin: '' });
      loadPeriodos();
      alert('Período creado exitosamente');
    } catch (error) {
      console.error('Error creating periodo:', error);
      alert('Error al crear período');
    }
  };

  const handleProcessNomina = async (periodoId) => {
    try {
      await processNomina(periodoId);
      loadPeriodos();
      alert('Nómina procesada exitosamente');
      setNominaDetalles(null);
    } catch (error) {
      console.error('Error processing nomina:', error);
      alert('Error al procesar nómina');
    }
  };

  const handleViewNomina = async (periodo) => {
    try {
      const periodoId = periodo.id || periodo;
      const response = await getNominaByPeriod(periodoId);
      setSelectedPeriodo(periodo);
      if (response && response.data) {
        setNominaDetalles(response.data);
      } else if (Array.isArray(response)) {
        setNominaDetalles(response);
      } else {
        setNominaDetalles([]);
      }
    } catch (error) {
      console.error('Error loading nomina details:', error);
      setNominaDetalles([]);
    }
  };

  const handleClosePeriodo = async (periodo) => {
    try {
      const periodoId = periodo.id || periodo;
      await closeNominaPeriod(periodoId);
      loadPeriodos();
      alert('Período cerrado exitosamente');
    } catch (error) {
      console.error('Error closing periodo:', error);
      alert('Error al cerrar período');
    }
  };

  const handleStatusChange = async (id, newStatus) => {
    try {
      const result = await updateEmployeeStatus(id, newStatus);
      if (result.success) {
        alert('Estado actualizado');
        loadData();
      }
    } catch (error) {
      console.error('Error updating status:', error);
    }
  };

  const handleRequestStatus = async (id, estado) => {
    try {
      const result = await updateRequestStatus(id, estado);
      if (result.success) {
        alert('Solicitud actualizada');
        loadData();
      }
    } catch (error) {
      console.error('Error updating request:', error);
    }
  };

  const handleLogout = () => {
    authLogout();
  };

  const loadNominaReport = async () => {
    setReportLoading(true);
    try {
      const data = await getNominaReport();
      setNominaReport(data);
    } catch (error) {
      console.error('Error loading payroll report:', error);
      alert('Error al cargar el reporte de nómina');
    } finally {
      setReportLoading(false);
    }
  };

  const loadAsistenciaReport = async () => {
    setReportLoading(true);
    try {
      const data = await getAsistenciaReport();
      setAsistenciaReport(data);
    } catch (error) {
      console.error('Error loading attendance report:', error);
      alert('Error al cargar el reporte de asistencia');
    } finally {
      setReportLoading(false);
    }
  };

  const loadDepartamentosReport = async () => {
    setReportLoading(true);
    try {
      const data = await getDepartamentosReport();
      setDepartamentosReport(data);
    } catch (error) {
      console.error('Error loading departments report:', error);
      alert('Error al cargar el reporte de departamentos');
    } finally {
      setReportLoading(false);
    }
  };

  const renderNavItem = (id, icon, label) => (
    <Link 
      to={`#${id}`} 
      className={`nav-item ${activeSection === id ? 'active' : ''}`}
      onClick={(e) => { e.preventDefault(); setActiveSection(id); }}
    >
      <div dangerouslySetInnerHTML={{ __html: icon }} />
      <span>{label}</span>
    </Link>
  );

  const icons = {
    dashboard: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M218.83,103.77l-80-75.48a1.14,1.14,0,0,1-.11-.11,16,16,0,0,0-21.53,0l-.11.11L37.17,103.77A16,16,0,0,0,32,115.55V208a16,16,0,0,0,16,16H96a16,16,0,0,0,16-16V160h32v48a16,16,0,0,0,16,16h48a16,16,0,0,0,16-16V115.55A16,16,0,0,0,218.83,103.77Z"></path></svg>',
    employees: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M117.25,157.92a60,60,0,1,0-66.5,0A95.83,95.83,0,0,0,3.53,195.63a8,8,0,1,0,13.4,8.74,80,80,0,0,1,134.14,0,8,8,0,0,0,13.4-8.74A95.83,95.83,0,0,0,117.25,157.92ZM40,108a44,44,0,1,1,44,44A44.05,44.05,0,0,1,40,108Zm210.14,98.7a8,8,0,0,1-11.07-2.33A79.83,79.83,0,0,0,172,168a8,8,0,0,1,0-16,44,44,0,1,0-16.34-84.87a8,8,0,1,1-5.94-14.85,60,60,0,0,1,55.53,105.64,95.83,95.83,0,0,1,47.22,37.71A8,8,0,0,1,250.14,206.7Z"></path></svg>',
    payroll: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M152,120H136V56h8a32,32,0,0,1,32,32,8,8,0,0,0,16,0,48.05,48.05,0,0,0-48-48h-8V24a8,8,0,0,0-16,0V40h-8a48,48,0,0,0,0,96h8v64H104a32,32,0,0,1-32-32,8,8,0,0,0-16,0,48.05,48.05,0,0,0,48,48h16v16a8,8,0,0,0,16,0V216h16a48,48,0,0,0,0-96Z"></path></svg>',
    reports: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M216,40H136V24a8,8,0,0,0-16,0V40H40A16,16,0,0,0,24,56V176a16,16,0,0,0,16,16H79.36L57.75,219a8,8,0,0,0,12.5,10l29.59-37h56.32l29.59,37a8,8,0,1,0,12.5-10l-21.61-27H216a16,16,0,0,0,16-16V56A16,16,0,0,0,216,40Z"></path></svg>',
    system: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M216,130.16q.06-2.16,0-4.32l14.92-18.64a8,8,0,0,0,1.48-7.06,107.6,107.6,0,0,0-10.88-26.25,8,8,0,0,0-6-3.93l-23.72-2.64q-1.48-1.56-3-3L186,40.54a8,8,0,0,0-3.94-6,107.29,107.29,0,0,0-26.25-10.86,8,8,0,0,0-7.06,1.48L130.16,40Q128,40,125.84,40L107.2,25.11a8,8,0,0,0-7.06-1.48A107.6,107.6,0,0,0,73.89,34.51a8,8,0,0,0-3.93,6L67.32,64.27q-1.56,1.49-3,3L40.54,70a8,8,0,0,0-6,3.94,107.71,107.71,0,0,0-10.87,26.25,8,8,0,0,0,1.49,7.06L40,125.84Q40,128,40,130.16L25.11,148.8a8,8,0,0,0-1.48,7.06,107.6,107.6,0,0,0,10.88,26.25,8,8,0,0,0,6,3.93l23.72,2.64q1.49,1.56,3,3L70,215.46a8,8,0,0,0,3.94,6,107.71,107.71,0,0,0,26.25,10.87,8,8,0,0,0,7.06-1.49L125.84,216q2.16.06,4.32,0l18.64,14.92a8,8,0,0,0,7.06,1.48,107.21,107.21,0,0,0,26.25-10.88,8,8,0,0,0,3.93-6l2.64-23.72q1.56-1.48,3-3L215.46,186a8,8,0,0,0,6-3.94,107.71,107.71,0,0,0,10.87-26.25,8,8,0,0,0-1.49-7.06Z"></path></svg>',
    help: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M140,180a12,12,0,1,1-12-12A12,12,0,0,1,140,180ZM128,72c-22.06,0-40,16.15-40,36v4a8,8,0,0,0,16,0v-4c0-11,10.77-20,24-20s24,9,24,20-10.77,20-24,20a8,8,0,0,0-8,8v8a8,8,0,0,0,16,0v-.72c18.24-3.35,32-17.9,32-35.28C168,88.15,150.06,72,128,72Z"></path></svg>',
    logout: '<svg xmlns="http://www.w3.org/2000/svg" width="20px" height="20px" fill="currentColor" viewBox="0 0 256 256"><path d="M120,216a8,8,0,0,1-8,8H48a8,8,0,0,1-8-8V40a8,8,0,0,1,8-8h64a8,8,0,0,1,0,16H56v160h56A8,8,0,0,1,120,216ZM178.83,133.66l-40-40a8,8,0,0,0-11.32,11.32L156.69,134H88a8,8,0,0,0,0,16h68.66l-29.17,29.17a8,8,0,0,0,11.32,11.32l40-40A8,8,0,0,0,178.83,133.66Z"></path></svg>'
  };

  if (loading) {
    return <div className="loading">Cargando...</div>;
  }

  return (
    <div className="main-container">
      <aside className="sidebar">
        <div className="sidebar-section">
          <div className="user-profile-summary">
            <div className="avatar">
              <span>AD</span>
            </div>
            <div className="user-info">
              <h2>Administrador</h2>
              <p>Admin</p>
            </div>
          </div>
        </div>

        <nav className="sidebar-nav">
          {renderNavItem('dashboard', icons.dashboard, 'Dashboard')}
          {renderNavItem('empleados', icons.employees, 'Empleados')}
          {renderNavItem('solicitudes', icons.payroll, 'Solicitudes')}
          {renderNavItem('nomina', icons.payroll, 'Nómina')}
          {renderNavItem('informes', icons.reports, 'Informes')}
          {renderNavItem('sistema', icons.system, 'Sistema')}
          {renderNavItem('ayuda', icons.help, 'Ayuda')}
        </nav>

        <div className="sidebar-footer">
          <Link to="#" className="nav-item" onClick={handleLogout}>
            <div dangerouslySetInnerHTML={{ __html: icons.logout }} />
            <span>Cerrar Sesión</span>
          </Link>
        </div>
      </aside>

      <main className="content">
        <div className="mb-6">
          <h1>Panel de Administrador</h1>
        </div>

        {/* Dashboard */}
        {activeSection === 'dashboard' && (
          <div className="mb-8">
            <h2>Resumen</h2>
            <div className="cards-grid">
              <div className="info-card">
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M117.25,157.92a60,60,0,1,0-66.5,0A95.83,95.83,0,0,0,3.53,195.63a8,8,0,1,0,13.4,8.74,80,80,0,0,1,134.14,0,8,8,0,0,0,13.4-8.74A95.83,95.83,0,0,0,117.25,157.92Z"></path></svg>
                  </div>
                  <h3 className="card-title">Total Empleados</h3>
                </div>
                <p className="card-description" style={{ fontSize: '24px', fontWeight: 'bold', marginTop: '12px' }}>{employees.length}</p>
              </div>
              <div className="info-card">
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M213.66,82.34l-56-56A8,8,0,0,0,152,24H56A16,16,0,0,0,40,40V216a16,16,0,0,0,16,16H200a16,16,0,0,0,16-16V88A8,8,0,0,0,213.66,82.34Z"></path></svg>
                  </div>
                  <h3 className="card-title">Solicitudes Pendientes</h3>
                </div>
                <p className="card-description" style={{ fontSize: '24px', fontWeight: 'bold', marginTop: '12px' }}>{pendingRequests.length}</p>
                <button 
                  className="btn btn-sm btn-primary"
                  style={{ marginTop: '12px' }}
                  onClick={() => setActiveSection('solicitudes')}
                >
                  Ver Solicitudes
                </button>
              </div>
              <div className="info-card">
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M240,208H224V96a16,16,0,0,0-16-16H144V32a16,16,0,0,0-24.88-13.32L39.12,72A16,16,0,0,0,32,85.34V208H16a8,8,0,0,0,0,16H240a8,8,0,0,0,0-16Z"></path></svg>
                  </div>
                  <h3 className="card-title">Permisos y Acceso</h3>
                </div>
                <p className="card-description">Admin - Acceso Completo</p>
              </div>
            </div>
          </div>
        )}

        {/* Employees */}
        {activeSection === 'empleados' && (
          <div className="mb-8">
            <h2>Gestión de Empleados</h2>
            <div className="card">
              <table className="table">
                <thead>
                  <tr>
                    <th>Nombre</th>
                    <th>Documento</th>
                    <th>Cargo</th>
                    <th>Departamento</th>
                    <th>Estado</th>
                    <th>Acciones</th>
                  </tr>
                </thead>
                <tbody>
                  {employees.length > 0 ? (
                    employees.map((emp) => (
                      <tr key={emp.id}>
                        <td>{emp.nombres} {emp.apellidos}</td>
                        <td>{emp.tipoDocumento} {emp.numeroDocumento}</td>
                        <td>{emp.cargo || 'N/A'}</td>
                        <td>{emp.departamento || 'N/A'}</td>
                        <td>
                          <span className={`badge ${emp.estado === 'activo' ? 'badge-success' : 'badge-danger'}`}>
                            {emp.estado}
                          </span>
                        </td>
                        <td>
                          <button 
                            className="btn btn-secondary"
                            onClick={() => handleStatusChange(emp.id, emp.estado === 'activo' ? 'inactivo' : 'activo')}
                          >
                            {emp.estado === 'activo' ? 'Desactivar' : 'Activar'}
                          </button>
                        </td>
                      </tr>
                    ))
                  ) : (
                    <tr>
                      <td colSpan="6" className="text-center">No hay empleados</td>
                    </tr>
                  )}
                </tbody>
              </table>
            </div>
          </div>
        )}

        {/* Requests */}
        {activeSection === 'solicitudes' && (
          <div className="mb-8">
            <h2>Gestión de Solicitudes</h2>
            <div className="card">
              {pendingRequests.length > 0 ? (
                <table className="table">
                  <thead>
                    <tr>
                      <th>Empleado</th>
                      <th>Tipo de Solicitud</th>
                      <th>Descripción</th>
                      <th>Fecha</th>
                      <th>Estado</th>
                      <th>Acciones</th>
                    </tr>
                  </thead>
                  <tbody>
                    {pendingRequests.map((req) => (
                      <tr key={req.id}>
                        <td>{req.empleado_nombres} {req.empleado_apellidos}</td>
                        <td>{req.tipo_solicitud}</td>
                        <td>{req.descripcion}</td>
                        <td>{new Date(req.fecha_creacion).toLocaleDateString('es-ES')}</td>
                        <td>
                          <span className="badge badge-warning">{req.estado}</span>
                        </td>
                        <td>
                          <button 
                            className="btn btn-sm btn-primary"
                            style={{ marginRight: '8px' }}
                            onClick={() => handleRequestStatus(req.id, 'aprobado')}
                          >
                            Aprobar
                          </button>
                          <button 
                            className="btn btn-sm btn-danger"
                            onClick={() => handleRequestStatus(req.id, 'rechazado')}
                          >
                            Rechazar
                          </button>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              ) : (
                <div style={{ textAlign: 'center', padding: '32px' }}>
                  <p className="card-description">No hay solicitudes pendientes</p>
                </div>
              )}
            </div>
          </div>
        )}

        {/* Payroll */}
        {activeSection === 'nomina' && (
          <div className="mb-8">
            <h2>Gestión de Nómina</h2>
            <div className="card">
              {nominaReport && nominaReport.success ? (
                <div style={{ padding: '24px' }}>
                  <h3 style={{ marginBottom: '16px' }}>{nominaReport.titulo}</h3>
                  <div className="cards-grid" style={{ marginBottom: '24px' }}>
                    <div className="info-card">
                      <p className="text-label">Período</p>
                      <p className="text-value">{nominaReport.periodo}</p>
                    </div>
                    <div className="info-card">
                      <p className="text-label">Total Empleados</p>
                      <p className="text-value">{nominaReport.total_empleados}</p>
                    </div>
                    <div className="info-card">
                      <p className="text-label">Total Salarios</p>
                      <p className="text-value">${nominaReport.total_salarios?.toLocaleString('es-CO')}</p>
                    </div>
                    <div className="info-card">
                      <p className="text-label">Total Neto</p>
                      <p className="text-value" style={{ color: '#22c55e' }}>${nominaReport.total_neto?.toLocaleString('es-CO')}</p>
                    </div>
                  </div>
                  <div className="card">
                    <h4 style={{ marginBottom: '16px' }}>Detalles por Empleado</h4>
                    <table className="table">
                      <thead>
                        <tr>
                          <th>Nombre</th>
                          <th>Cargo</th>
                          <th>Salario</th>
                          <th>Estado</th>
                        </tr>
                      </thead>
                      <tbody>
                        {nominaReport.empleados?.map((emp, idx) => (
                          <tr key={idx}>
                            <td>{emp.nombre}</td>
                            <td>{emp.cargo}</td>
                            <td>${emp.salario?.toLocaleString('es-CO')}</td>
                            <td><span className="badge badge-success">{emp.estado}</span></td>
                          </tr>
                        ))}
                      </tbody>
                    </table>
                  </div>
                  <button className="btn btn-secondary" style={{ marginTop: '16px' }} onClick={() => setNominaReport(null)}>
                    Cerrar Reporte
                  </button>
                </div>
              ) : (
                <div style={{ padding: '32px', textAlign: 'center' }}>
                  <div style={{ fontSize: '48px', marginBottom: '16px' }}>💰</div>
                  <h3 style={{ marginBottom: '12px', fontSize: '18px', fontWeight: '600' }}>Procesamiento de Nómina</h3>
                  <p className="card-description" style={{ marginBottom: '24px' }}>
                    Gestiona períodos de nómina, cálculo de salarios, deducciones y generación de recibos
                  </p>
                  <div className="btn-group" style={{ justifyContent: 'center' }}>
                    <button 
                      className="btn btn-primary"
                      onClick={loadNominaReport}
                      disabled={reportLoading}
                    >
                      {reportLoading ? 'Cargando...' : 'Ver Período Actual'}
                    </button>
                    <button className="btn btn-secondary">Ver Histórico</button>
                  </div>
                </div>
              )}
            </div>
          </div>
        )}

        {/* Reports */}
        {activeSection === 'informes' && (
          <div className="mb-8">
            <h2>Informes y Reportes</h2>
            {asistenciaReport && asistenciaReport.success ? (
              <div className="card" style={{ padding: '24px' }}>
                <h3 style={{ marginBottom: '16px' }}>{asistenciaReport.titulo}</h3>
                <div className="cards-grid" style={{ marginBottom: '24px' }}>
                  <div className="info-card">
                    <p className="text-label">Período</p>
                    <p className="text-value">{asistenciaReport.periodo}</p>
                  </div>
                  <div className="info-card">
                    <p className="text-label">Total Registros</p>
                    <p className="text-value">{asistenciaReport.total_registros}</p>
                  </div>
                  <div className="info-card">
                    <p className="text-label">Presentes</p>
                    <p className="text-value" style={{ color: '#22c55e' }}>{asistenciaReport.dias_presentes}</p>
                  </div>
                  <div className="info-card">
                    <p className="text-label">Porcentaje Asistencia</p>
                    <p className="text-value">{asistenciaReport.porcentaje_asistencia?.toFixed(1)}%</p>
                  </div>
                </div>
                <div className="card">
                  <h4 style={{ marginBottom: '16px' }}>Detalles de Asistencia</h4>
                  <table className="table">
                    <thead>
                      <tr>
                        <th>Empleado</th>
                        <th>Fecha Entrada</th>
                        <th>Fecha Salida</th>
                        <th>Estado</th>
                      </tr>
                    </thead>
                    <tbody>
                      {asistenciaReport.asistencias?.slice(0, 10).map((asist, idx) => (
                        <tr key={idx}>
                          <td>{asist.empleado}</td>
                          <td>{asist.fecha_entrada}</td>
                          <td>{asist.fecha_salida}</td>
                          <td><span className="badge badge-info">{asist.estado}</span></td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
                <button className="btn btn-secondary" style={{ marginTop: '16px' }} onClick={() => setAsistenciaReport(null)}>
                  Cerrar Reporte
                </button>
              </div>
            ) : (
              <div className="card">
                <div style={{ padding: '32px' }}>
                  <div className="cards-grid">
                    <div className="info-card">
                      <div className="card-header">
                        <div className="card-icon">
                          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M232,48H24a8,8,0,0,0-8,8v144a8,8,0,0,0,8,8H232a8,8,0,0,0,8-8V56A8,8,0,0,0,232,48Z"></path></svg>
                        </div>
                        <h3 className="card-title">Reporte de Nómina</h3>
                      </div>
                      <p className="card-description">Genera reportes de nóminas por período</p>
                      <button 
                        className="btn btn-sm btn-primary" 
                        style={{ marginTop: '12px' }}
                        onClick={loadNominaReport}
                        disabled={reportLoading}
                      >
                        {reportLoading ? 'Cargando...' : 'Generar'}
                      </button>
                    </div>
                    <div className="info-card">
                      <div className="card-header">
                        <div className="card-icon">
                          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M128,24A104,104,0,1,0,232,128,104.11,104.11,0,0,0,128,24Zm64,112H136v56a8,8,0,0,1-16,0V136H64a8,8,0,0,1,0-16h56V64a8,8,0,0,1,16,0v56h56a8,8,0,0,1,0,16Z"></path></svg>
                        </div>
                        <h3 className="card-title">Reporte de Asistencia</h3>
                      </div>
                      <p className="card-description">Análisis de asistencia de empleados</p>
                      <button 
                        className="btn btn-sm btn-primary" 
                        style={{ marginTop: '12px' }}
                        onClick={loadAsistenciaReport}
                        disabled={reportLoading}
                      >
                        {reportLoading ? 'Cargando...' : 'Generar'}
                      </button>
                    </div>
                    <div className="info-card">
                      <div className="card-header">
                        <div className="card-icon">
                          <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M92,196a12,12,0,1,1-12-12A12,12,0,0,1,92,196Zm140-12a12,12,0,1,0,12,12A12,12,0,0,0,232,184Zm0-54a12,12,0,1,0,12,12A12,12,0,0,0,232,130ZM92,142a12,12,0,1,1-12-12A12,12,0,0,1,92,142Zm140-54a12,12,0,1,0,12,12A12,12,0,0,0,232,88ZM92,88a12,12,0,1,1-12-12A12,12,0,0,1,92,88Z"></path></svg>
                        </div>
                        <h3 className="card-title">Reporte Personalizado</h3>
                      </div>
                      <p className="card-description">Crea reportes personalizados</p>
                      <button 
                        className="btn btn-sm btn-primary" 
                        style={{ marginTop: '12px' }}
                        onClick={loadDepartamentosReport}
                        disabled={reportLoading}
                      >
                        {reportLoading ? 'Cargando...' : 'Crear'}
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            )}
          </div>
        )}

{/* Help */}
        {activeSection === 'ayuda' && (
          <div className="mb-8">
            <h2>Centro de Ayuda y Soporte</h2>
            <div className="card">
              <div style={{ padding: '32px' }}>
                <div className="cards-grid">
                  <div className="info-card">
                    <div className="card-header">
                      <div className="card-icon">
                        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M140,180a12,12,0,1,1-12-12A12,12,0,0,1,140,180ZM128,72c-22.06,0-40,16.15-40,36v4a8,8,0,0,0,16,0v-4c0-11,10.77-20,24-20s24,9,24,20-10.77,20-24,20a8,8,0,0,0-8,8v8a8,8,0,0,0,16,0v-.72c18.24-3.35,32-17.9,32-35.28C168,88.15,150.06,72,128,72Z"></path></svg>
                      </div>
                      <h3 className="card-title">Preguntas Frecuentes</h3>
                    </div>
                    <p className="card-description">Encuentra respuestas a preguntas comunes</p>
                    <button className="btn btn-sm btn-primary" style={{ marginTop: '12px' }} onClick={() => setShowFAQ(true)}>
                      Ver FAQ
                    </button>
                  </div>
                  <div className="info-card">
                    <div className="card-header">
                      <div className="card-icon">
                        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M220,48H56V32a8,8,0,0,0-16,0V48H32a16,16,0,0,0-16,16V208a16,16,0,0,0,16,16H224a16,16,0,0,0,16-16V64A16,16,0,0,0,220,48Z"></path></svg>
                      </div>
                      <h3 className="card-title">Documentación</h3>
                    </div>
                    <p className="card-description">Manuales y guías de uso del sistema</p>
                    <button className="btn btn-sm btn-primary" style={{ marginTop: '12px' }} onClick={() => setShowDocs(true)}>
                      Documentos
                    </button>
                  </div>
                  <div className="info-card">
                    <div className="card-header">
                      <div className="card-icon">
                        <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M228.66,72A8,8,0,0,1,240,80v48a8,8,0,0,1-8,8H216v32a8,8,0,0,1-8,8h-16v8a8,8,0,0,1-16,0V176H88a8,8,0,0,1-8-8V80a8,8,0,0,1,8-8H232A8,8,0,0,1,228.66,72ZM16,112A16,16,0,0,0,0,128v96a16,16,0,0,0,16,16H80a16,16,0,0,0,16-16V128A16,16,0,0,0,80,112Z"></path></svg>
                      </div>
                      <h3 className="card-title">Contacto de Soporte</h3>
                    </div>
                    <p className="card-description">Contacta al equipo de soporte técnico</p>
                    <button className="btn btn-sm btn-primary" style={{ marginTop: '12px' }} onClick={() => setShowContact(true)}>
                      Contactar
                    </button>
                  </div>
                </div>
              </div>
            </div>
            
            {/* FAQ Modal */}
            {showFAQ && (
              <div className="modal-overlay" onClick={() => setShowFAQ(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Preguntas Frecuentes</h3>
                  <div className="faq-list">
                    {[
                      { q: '¿Cómo registro un nuevo empleado?', a: 'Vaya a la sección Empleados y haga clic en el botón "Agregar Empleado". Complete los datos requeridos y guarde.' },
                      { q: '¿Cómo procesan la nómina?', a: 'Vaya a Nómina, cree un nuevo período y luego haga clic en "Procesar Nómina" para calcular los pagos.' },
                      { q: '¿Cómo apruebo solicitudes?', a: 'En la sección Solicitudes, revice las solicitudes pendientes y use los botones Aprobar o Rechazar.' },
                      { q: '¿Cómo genero reportes?', a: 'Vaya a Informes y seleccione el tipo de reporte desea generar.' }
                    ].map((faq, idx) => (
                      <div key={idx} className="faq-item" onClick={() => setSelectedFaq(selectedFaq === idx ? null : idx)}>
                        <div className="faq-question">{faq.q}</div>
                        {selectedFaq === idx && <div className="faq-answer">{faq.a}</div>}
                      </div>
                    ))}
                  </div>
                  <button className="btn btn-secondary" onClick={() => { setShowFAQ(false); setSelectedFaq(null); }}>Cerrar</button>
                </div>
              </div>
            )}
            
            {/* Docs Modal */}
            {showDocs && (
              <div className="modal-overlay" onClick={() => setShowDocs(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Documentación del Sistema</h3>
                  <div className="docs-content">
                    <h4>Manual de Usuario</h4>
                    <p>Sisnom es un sistema de gestión de nómina que permite:</p>
                    <ul>
                      <li>Gestionar empleados y sus contratos</li>
                      <li>Controlar asistencia</li>
                      <li>Procesar nómina mensual</li>
                      <li>Gestionar solicitudes de permisos</li>
                      <li>Generar reportes</li>
                    </ul>
                    <p><strong>Roles disponibles:</strong></p>
                    <ul>
                      <li><strong>Admin:</strong> Acceso completo al sistema</li>
                      <li><strong>Contador:</strong> Gestión de nómina y reportes</li>
                      <li><strong>Recursos Humanos:</strong> Gestión de empleados y solicitudes</li>
                      <li><strong>Empleado:</strong> Ver su información y hacer solicitudes</li>
                    </ul>
                  </div>
                  <button className="btn btn-secondary" onClick={() => setShowDocs(false)}>Cerrar</button>
                </div>
              </div>
            )}
            
            {/* Contact Modal */}
            {showContact && (
              <div className="modal-overlay" onClick={() => setShowContact(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Contacto de Soporte</h3>
                  <div className="contact-content">
                    <p><strong>Equipo de Soporte Sisnom</strong></p>
                    <p>Email: soporte@sisnom.com</p>
                    <p>Teléfono: (1) 555-1234</p>
                    <p>Horario: Lun-Vie 8am-6pm</p>
                    <textarea placeholder="Escriba su mensaje..." rows={4} style={{ width: '100%', marginTop: '16px', padding: '8px' }}></textarea>
                  </div>
                  <button className="btn btn-primary" style={{ marginTop: '12px' }} onClick={() => { alert('Mensaje enviado'); setShowContact(false); }}>Enviar Mensaje</button>
                  <button className="btn btn-secondary" style={{ marginTop: '8px' }} onClick={() => setShowContact(false)}>Cerrar</button>
                </div>
              </div>
            )}
          </div>
        )}
{activeSection === 'sistema' && (
          <div className="mb-8">
            <h2>Gestión del Sistema</h2>
            <div className="cards-grid">
              <div className="info-card" style={{ cursor: 'pointer', transition: 'all 0.2s' }}>
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M240,208H224V96a16,16,0,0,0-16-16H144V32a16,16,0,0,0-24.88-13.32L39.12,72A16,16,0,0,0,32,85.34V208H16a8,8,0,0,0,0,16H240a8,8,0,0,0,0-16Z"></path></svg>
                  </div>
                  <h3 className="card-title">Configuración de la Empresa</h3>
                </div>
<p className="card-description">NIT: {companyForm.nit || 'No configurado'}</p>
                <button className="btn btn-sm btn-secondary" style={{ marginTop: '12px' }} onClick={(e) => { e.stopPropagation(); setShowCompanyConfig(true); }}>
                  Editar
                </button>
              </div>
              <div className="info-card" style={{ cursor: 'pointer', transition: 'all 0.2s' }}>
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M244.8,150.4a8,8,0,0,1-11.2-1.6A51.6,51.6,0,0,0,192,128a8,8,0,0,1-7.37-4.89,8,8,0,0,1,0-6.22A8,8,0,0,1,192,112a24,24,0,1,0-23.24-30,8,8,0,1,1-15.5-4A40,40,0,1,1,219,117.51a67.94,67.94,0,0,1,27.43,21.68A8,8,0,0,1,244.8,150.4Z"></path></svg>
                  </div>
                  <h3 className="card-title">Roles y Permisos</h3>
                </div>
                <p className="card-description">Define roles, permisos y niveles de acceso</p>
                <button className="btn btn-sm btn-primary" style={{ marginTop: '12px' }} onClick={() => setShowRoles(true)}>
                  Gestionar
                </button>
              </div>
              <div className="info-card" style={{ cursor: 'pointer', transition: 'all 0.2s' }}>
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M208,40H48A16,16,0,0,0,32,56v58.78c0,89.61,75.82,119.34,91,124.39a15.53,15.53,0,0,0,10,0c15.2-5.05,91-34.78,91-124.39V56A16,16,0,0,0,208,40Z"></path></svg>
                  </div>
                  <h3 className="card-title">Auditoría y Seguridad</h3>
                </div>
                <p className="card-description">Supervisa logs, cambios y actividades del sistema</p>
                <button className="btn btn-sm btn-primary" style={{ marginTop: '12px' }} onClick={() => setShowAudit(true)}>
                  Ver Auditoría
                </button>
              </div>
              <div className="info-card" style={{ cursor: 'pointer', transition: 'all 0.2s' }}>
                <div className="card-header">
                  <div className="card-icon">
                    <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 256 256"><path d="M229.66,114.34l-128-128a8,8,0,0,0-11.32,0l-128,128a8,8,0,0,0,11.32,11.32L96,57.66V216a8,8,0,0,0,16,0V57.66l102.34,102.34a8,8,0,0,0,11.32-11.32Z"></path></svg>
                  </div>
                  <h3 className="card-title">Respaldos</h3>
                </div>
                <p className="card-description">Realiza copias de seguridad del sistema</p>
                <button className="btn btn-sm btn-primary" style={{ marginTop: '12px' }} onClick={() => setShowBackups(true)}>
                  Respaldar
                </button>
              </div>
            </div>
            
            {/* Company Config Modal */}
            {showCompanyConfig && (
              <div className="modal-overlay" onClick={() => setShowCompanyConfig(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Configuración de la Empresa</h3>
                  <div className="form-group">
                    <label>Nombre de la Empresa</label>
                    <input type="text" value={companyForm.nombre} onChange={e => setCompanyForm({...companyForm, nombre: e.target.value})} />
                  </div>
                  <div className="form-group">
                    <label>NIT</label>
                    <input type="text" value={companyForm.nit} onChange={e => setCompanyForm({...companyForm, nit: e.target.value})} />
                  </div>
                  <div className="form-group">
                    <label>Dirección</label>
                    <input type="text" value={companyForm.direccion} onChange={e => setCompanyForm({...companyForm, direccion: e.target.value})} />
                  </div>
                  <div className="form-group">
                    <label>Teléfono</label>
                    <input type="text" value={companyForm.telefono} onChange={e => setCompanyForm({...companyForm, telefono: e.target.value})} />
                  </div>
                  <div className="form-group">
                    <label>Email</label>
                    <input type="email" value={companyForm.email} onChange={e => setCompanyForm({...companyForm, email: e.target.value})} />
                  </div>
                  <button className="btn btn-primary" style={{ marginTop: '12px' }} onClick={() => { alert('Configuración guardada'); setShowCompanyConfig(false); }}>Guardar</button>
                  <button className="btn btn-secondary" style={{ marginTop: '8px' }} onClick={() => setShowCompanyConfig(false)}>Cerrar</button>
                </div>
              </div>
            )}
            
            {/* Roles Modal */}
            {showRoles && (
              <div className="modal-overlay" onClick={() => setShowRoles(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Roles y Permisos</h3>
                  <div className="roles-list">
                    {[
                      { role: 'Admin', desc: 'Acceso completo al sistema', perms: ['Todo'] },
                      { role: 'Contador', desc: 'Gestión de nómina y reportes', perms: ['Ver nóminas', 'Generar reportes'] },
                      { role: 'Recursos Humanos', desc: 'Gestión de empleados y solicitudes', perms: ['Ver empleados', 'Crear empleados', 'Aprobar solicitudes'] },
                      { role: 'Empleado', desc: 'Ver su información y hacer solicitudes', perms: ['Ver perfil', 'Crear solicitudes'] }
                    ].map((r, idx) => (
                      <div key={idx} className="role-item">
                        <strong>{r.role}</strong>: {r.desc}
                        <div className="perm-list">Permisos: {r.perms.join(', ')}</div>
                      </div>
                    ))}
                  </div>
                  <button className="btn btn-secondary" style={{ marginTop: '12px' }} onClick={() => setShowRoles(false)}>Cerrar</button>
                </div>
              </div>
            )}
            
            {/* Audit Modal */}
            {showAudit && (
              <div className="modal-overlay" onClick={() => setShowAudit(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Auditoría y Seguridad</h3>
                  <div className="audit-list">
                    <p>Registro de actividades del sistema:</p>
                    <ul>
                      <li>2024-01-15 10:30: Admin inició sesión</li>
                      <li>2024-01-15 10:35: Admin creó empleado Juan Pérez</li>
                      <li>2024-01-15 11:00: Admin procesó nómina Enero</li>
                      <li>2024-01-15 14:20: Admin aprobó solicitud #45</li>
                    </ul>
                  </div>
                  <button className="btn btn-secondary" style={{ marginTop: '12px' }} onClick={() => setShowAudit(false)}>Cerrar</button>
                </div>
              </div>
            )}
            
            {/* Backups Modal */}
            {showBackups && (
              <div className="modal-overlay" onClick={() => setShowBackups(false)}>
                <div className="modal-content" onClick={e => e.stopPropagation()}>
                  <h3>Respaldos del Sistema</h3>
                  <div className="backups-list">
                    <p>Últimos respaldos:</p>
                    <ul>
                      <li>Respaldo automático - 2024-01-15 02:00</li>
                      <li>Respaldo manual - 2024-01-10 18:30</li>
                      <li>Respaldo automático - 2024-01-08 02:00</li>
                    </ul>
                  </div>
                  <button className="btn btn-primary" style={{ marginTop: '12px' }} onClick={() => { alert('Respaldar ahora'); setShowBackups(false); }}>Crear Respaldo Ahora</button>
                  <button className="btn btn-secondary" style={{ marginTop: '8px' }} onClick={() => setShowBackups(false)}>Cerrar</button>
                </div>
              </div>
            )}
          </div>
        )}
      </main>
    </div>
  );
};

export default AdminDashboard;

