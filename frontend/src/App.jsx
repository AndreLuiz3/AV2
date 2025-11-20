import { Routes, Route, Link } from 'react-router-dom'
import Home from './pages/Home'
import Alunos from './pages/Alunos'

export default function App() {
  return (
    <div>
      <nav style={{ display: "flex", gap: "20px", padding: "10px" }}>
        <Link to="/">Home</Link>
        <Link to="/alunos">Alunos</Link>
      </nav>

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/alunos" element={<Alunos />} />
      </Routes>
    </div>
  )
}
