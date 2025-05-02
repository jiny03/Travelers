function submitVote() {
    const field = document.getElementById("field-select").value;

    fetch("/TravelPlanner/vote", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: new URLSearchParams({
            proposalId: 1,
            field: field
        })
    })
    .then(response => response.json())
    .then(data => {
        const responseDiv = document.getElementById("response");
        if (data.error) {
            responseDiv.innerText = "Error: " + data.error;
            responseDiv.style.color = "red";
        } else {
            responseDiv.innerText = `Voted for ${data.field}. Total votes: ${data.votes}`;
            responseDiv.style.color = "green";
        }
    })
    .catch(error => {
        document.getElementById("response").innerText = "Network error: " + error;
    });
}

function fetchVoteCounts(proposalId) {
    fetch(`/GetVoteCounts?proposalId=${proposalId}`)
        .then(response => response.json())
        .then(data => {
            for (let field in data) {
                const count = data[field];
                const el = document.getElementById(`votes-${field}`);
                if (el) el.textContent = count;
            }
        })
        .catch(err => console.error("Vote count fetch failed:", err));
}

setInterval(() => fetchVoteCounts(1), 5000); // Replace 1 with actual proposalId

