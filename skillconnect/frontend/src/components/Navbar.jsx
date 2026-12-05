import { Link, NavLink, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
export default function Navbar() {
 const { user, logout } = useAuth(); const navigate = useNavigate();
 return <header className="nav"><Link className="brand" to="/courses">Skill<span>Connect</span></Link><nav>
 <NavLink to="/courses">Courses</NavLink>{user?.role === 'STUDENT' && <NavLink to="/my-enrollments">My Enrollments</NavLink>}
 {user?.role === 'ADMIN' && <NavLink to="/admin">Admin Dashboard</NavLink>}
 </nav><div className="nav-user">{user ? <><span>{user.name}</span><button className="btn btn-outline btn-small" onClick={() => {logout();navigate('/login');}}>Logout</button></> : <Link className="btn btn-primary btn-small" to="/login">Login</Link>}</div></header>;
}
