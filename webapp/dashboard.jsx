import React, { useEffect, useState } from 'react';
import { fetchPersonalProjects, fetchSharedProjects } from '../api/projectApi';
import { useNavigate } from 'react-router-dom';

export default function Dashboard() {
  const [personalProjects, setPersonalProjects] = useState([]);
  const [sharedProjects, setSharedProjects] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    async function loadProjects() {
      const personal = await fetchPersonalProjects();
      const shared = await fetchSharedProjects();
      setPersonalProjects(personal);
      setSharedProjects(shared);
    }
    loadProjects();
  }, []);

  return (
    <div style={{ padding: '20px' }}>
      <h1>Dashboard</h1>

      <section>
        <h2>My Projects</h2>
        {personalProjects.length === 0 ? (
          <p>No personal projects.</p>
        ) : (
          personalProjects.map(project => (
            <div key={project.projectID} style={cardStyle}>
              <h3>{project.name}</h3>
              <button onClick={() => navigate(`/project/${project.projectID}`)}>View Proposals</button>
            </div>
          ))
        )}
      </section>

      <section style={{ marginTop: '30px' }}>
        <h2>Shared Projects</h2>
        {sharedProjects.length === 0 ? (
          <p>No shared projects.</p>
        ) : (
          sharedProjects.map(project => (
            <div key={project.projectID} style={cardStyle}>
              <h3>{project.name}</h3>
              <button onClick={() => navigate(`/project/${project.projectID}`)}>View Proposals</button>
            </div>
          ))
        )}
      </section>
    </div>
  );
}

const cardStyle = {
  border: '1px solid #ccc',
  padding: '15px',
  marginBottom: '10px',
  borderRadius: '8px',
  backgroundColor: '#f9f9f9'
};

// jessica