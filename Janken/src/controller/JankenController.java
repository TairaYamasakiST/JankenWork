package controller;

import java.util.Random;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/janken")
public class JankenController extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse res)
  throws ServletException, IOException {
    String view = "/WEB-INF/views/janken.jsp";
    getServletContext().getRequestDispatcher(view).forward(req, res);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse res)
  throws ServletException, IOException {
    
    String myHand = req.getParameter("hand");
    String enemyHand = makeEnemyHand();
    
    String result = determineWinner(myHand, enemyHand);
    
    req.setAttribute("myhand", myHand);
    req.setAttribute("enemyhand", enemyHand);
    req.setAttribute("result", result);
    
    String view = "/WEB-INF/views/result.jsp";
    getServletContext().getRequestDispatcher(view).forward(req, res);
  }

  private String makeEnemyHand() {
    String[] choices = { "rock", "scissors", "paper" };
    Random random = new Random();
    int randomIndex = random.nextInt(choices.length);
    return choices[randomIndex];
  }

  private String determineWinner(String myHand, String enemyHand) {
    if (myHand.equals(enemyHand)) {
      return "引き分け";
    }
    if ((myHand.equals("rock") && enemyHand.equals("scissors")) ||
      (myHand.equals("scissors") && enemyHand.equals("paper")) ||
      (myHand.equals("paper") && enemyHand.equals("rock"))) 
    {
      return "勝ち";
    }
    return "負け";
  }
}