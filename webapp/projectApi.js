export async function fetchPersonalProjects() {
    const res = await fetch('/api/projects/personal');
    return await res.json();
  }
  
  export async function fetchSharedProjects() {
    const res = await fetch('/api/projects/shared');
    return await res.json();
  }
  
  export async function fetchProposals(projectId) {
    const res = await fetch(`/api/project/${projectId}/proposals`);
    return await res.json();
  }

  // jessica 