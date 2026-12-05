import { Link } from 'react-router-dom';
export default function CourseCard({ course }) {
 return <article className="course-card"><div className="course-icon">✦</div><span className="tag">{course.category}</span><h3>{course.title}</h3><p>{course.description}</p><div className="course-meta"><span>◷ {course.duration}</span><strong>₹{Number(course.fee).toLocaleString('en-IN')}</strong></div><Link className="btn btn-primary full" to={`/courses/${course.id}`}>View course</Link></article>;
}
