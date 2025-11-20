import { useEffect, useState } from "react";
import api from "../services/api";

function AlunosList() {
  const [alunos, setAlunos] = useState([]);

  useEffect(() => {
    api.get("/alunos")
      .then((res) => setAlunos(res.data))
      .catch((err) => console.error(err));
  }, []);

  return (
    <div>
      <h1>Alunos</h1>

      <button onClick={() => { localStorage.removeItem("token"); window.location.href = "/login"; }}>
        Logout
      </button>

      <ul>
        {alunos.map((a) => (
          <li key={a.id}>{a.nome} — {a.email}</li>
        ))}
      </ul>
    </div>
  );
}

export default AlunosList;
