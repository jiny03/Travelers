import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/vote")
public class VoteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Dummy proposal data
    private Map<Integer, Map<String, Integer>> votesByProposal = new HashMap<>();

    public VoteServlet() {
        super();
        // dummy data
        Map<String, Integer> fields = new HashMap<>();
        fields.put("Location", 0);
        fields.put("Cost", 0);
        fields.put("Activities", 0);
        fields.put("Date", 0);
        votesByProposal.put(1, fields);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int proposalId = Integer.parseInt(request.getParameter("proposalId"));
        String field = request.getParameter("field");

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        if (!votesByProposal.containsKey(proposalId)) {
            out.print("{\"error\": \"Proposal not found.\"}");
            return;
        }

        Map<String, Integer> fieldVotes = votesByProposal.get(proposalId);

        if (!fieldVotes.containsKey(field)) {
            out.print("{\"error\": \"Invalid field name.\"}");
            return;
        }

        int updatedVotes = fieldVotes.get(field) + 1;
        fieldVotes.put(field, updatedVotes);

        out.print("{\"message\": \"Vote recorded.\", \"proposalId\": " + proposalId +
                  ", \"field\": \"" + field + "\", \"votes\": " + updatedVotes + "}");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().append("Voting servlet active at: ").append(request.getContextPath());
    }
}
