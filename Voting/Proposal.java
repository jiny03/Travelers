// This is a temporary, dummy class to represent a proposal.

public class Proposal {
    private int proposalId;
    private String title;
    private Map<String, Integer> fieldVotes = new HashMap<>();

    public Proposal(int id, String title, List<String> fields) {
        this.proposalId = id;
        this.title = title;
        for (String field : fields) {
            fieldVotes.put(field, 0);
        }
    }

    public synchronized void vote(String field) {
        fieldVotes.put(field, fieldVotes.getOrDefault(field, 0) + 1);
    }

    public Map<String, Integer> getFieldVotes() {
        return fieldVotes;
    }

    public String getTitle() {
        return title;
    }
}
