import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;

public class Quiz extends Frame implements ActionListener {

    // Quiz questions, options, and answers
    String[] questions = {
        "Which company created Java?",
        "Which year was Java created?",
        "What was Java originally called?",
        "Who is credited with creating Java?"
    };

    String[][] options = {
        {"Sun Microsystems", "Starbucks", "Microsoft", "Alphabet"},
        {"1989", "1996", "1972", "1492"},
        {"Apple", "Latte", "Oak", "Koffing"},
        {"Steve Jobs", "Bill Gates", "James Gosling", "Mark Zuckerberg"}
    };

    char[] answers = {'A', 'B', 'C', 'C'};
    int index = 0;
    int correct_guesses = 0;
    int total_questions = questions.length;
    int result;
    int seconds = 10;

    Label textfield;
    TextArea textarea;
    Button buttonA, buttonB, buttonC, buttonD;
    Label answer_labelA, answer_labelB, answer_labelC, answer_labelD;
    Label time_label, seconds_left;
    Label number_right, percentage;

    Timer timer;
    TimerTask timerTask;

    public Quiz() {
        // Initialize the Frame
        setTitle("Quiz Application");
        setSize(650, 650);
        setBackground(new Color(50, 50, 50));
        setResizable(true);
        setLayout(new BorderLayout());

        // Initialize components
        textfield = new Label();
        textfield.setBackground(new Color(25, 25, 25));
        textfield.setForeground(new Color(25, 255, 0));
        textfield.setFont(new Font("Ink Free", Font.BOLD, 30));
        textfield.setAlignment(Label.CENTER);

        textarea = new TextArea();
        textarea.setBackground(new Color(25, 25, 25));
        textarea.setForeground(new Color(25, 255, 0));
        textarea.setFont(new Font("MV Boli", Font.BOLD, 25));
        textarea.setEditable(false);

        Panel optionsPanel = new Panel();
        optionsPanel.setLayout(new GridLayout(4, 2)); // Adjusted layout for options
        buttonA = new Button("A");
        buttonB = new Button("B");
        buttonC = new Button("C");
        buttonD = new Button("D");
        buttonA.setFont(new Font("MV Boli", Font.BOLD, 35));
        buttonB.setFont(new Font("MV Boli", Font.BOLD, 35));
        buttonC.setFont(new Font("MV Boli", Font.BOLD, 35));
        buttonD.setFont(new Font("MV Boli", Font.BOLD, 35));
        buttonA.addActionListener(this);
        buttonB.addActionListener(this);
        buttonC.addActionListener(this);
        buttonD.addActionListener(this);

        answer_labelA = new Label();
        answer_labelB = new Label();
        answer_labelC = new Label();
        answer_labelD = new Label();
        answer_labelA.setBackground(new Color(50, 50, 50));
        answer_labelA.setForeground(new Color(25, 255, 0));
        answer_labelB.setBackground(new Color(50, 50, 50));
        answer_labelB.setForeground(new Color(25, 255, 0));
        answer_labelC.setBackground(new Color(50, 50, 50));
        answer_labelC.setForeground(new Color(25, 255, 0));
        answer_labelD.setBackground(new Color(50, 50, 50));
        answer_labelD.setForeground(new Color(25, 255, 0));
        answer_labelA.setFont(new Font("MV Boli", Font.PLAIN, 35));
        answer_labelB.setFont(new Font("MV Boli", Font.PLAIN, 35));
        answer_labelC.setFont(new Font("MV Boli", Font.PLAIN, 35));
        answer_labelD.setFont(new Font("MV Boli", Font.PLAIN, 35));

        optionsPanel.add(buttonA);
        optionsPanel.add(answer_labelA);
        optionsPanel.add(buttonB);
        optionsPanel.add(answer_labelB);
        optionsPanel.add(buttonC);
        optionsPanel.add(answer_labelC);
        optionsPanel.add(buttonD);
        optionsPanel.add(answer_labelD);

        Panel timerPanel = new Panel();
        timerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        seconds_left = new Label(String.valueOf(seconds));
        seconds_left.setBackground(new Color(25, 25, 25));
        seconds_left.setForeground(new Color(255, 0, 0));
        seconds_left.setFont(new Font("Ink Free", Font.BOLD, 60));
        seconds_left.setAlignment(Label.CENTER);
        time_label = new Label("Timer");
        time_label.setBackground(new Color(50, 50, 50));
        time_label.setForeground(new Color(255, 0, 0));
        time_label.setFont(new Font("MV Boli", Font.PLAIN, 16));
        time_label.setAlignment(Label.CENTER);
        timerPanel.add(time_label);
        timerPanel.add(seconds_left);

        // Add components to Frame
        add(textfield, BorderLayout.NORTH);
        add(textarea, BorderLayout.CENTER);
        add(optionsPanel, BorderLayout.EAST);
        add(timerPanel, BorderLayout.SOUTH);

        // Set Frame visible
        setVisible(true);

        // Create Timer instance
        timer = new Timer();

        // Set window close operation
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Start the quiz
        nextQuestion();
    }

    public void nextQuestion() {
        if (index >= total_questions) {
            results();
        } else {
            textfield.setText("Question " + (index + 1));
            textarea.setText(questions[index]);
            answer_labelA.setText(options[index][0]);
            answer_labelB.setText(options[index][1]);
            answer_labelC.setText(options[index][2]);
            answer_labelD.setText(options[index][3]);

            startTimer();
        }
    }

    private void startTimer() {
        if (timerTask != null) {
            timerTask.cancel(); // Cancel previous timer task if it exists
        }
        timerTask = new TimerTask() {
            @Override
            public void run() {
                seconds--;
                seconds_left.setText(String.valueOf(seconds));
                if (seconds <= 0) {
                    displayAnswer();
                }
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0, 1000);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        char answer = ' '; // Declare the variable here

        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);

        if (e.getSource() == buttonA) {
            answer = 'A';
        } else if (e.getSource() == buttonB) {
            answer = 'B';
        } else if (e.getSource() == buttonC) {
            answer = 'C';
        } else if (e.getSource() == buttonD) {
            answer = 'D';
        }

        // Check if the selected answer is correct
        if (answer == answers[index]) {
            correct_guesses++;
        }

        displayAnswer();
    }

    public void displayAnswer() {
        if (timerTask != null) {
            timerTask.cancel(); // Cancel the timer task when displaying the answer
        }

        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);

        if (answers[index] != 'A')
            answer_labelA.setForeground(new Color(255, 0, 0));
        if (answers[index] != 'B')
            answer_labelB.setForeground(new Color(255, 0, 0));
        if (answers[index] != 'C')
            answer_labelC.setForeground(new Color(255, 0, 0));
        if (answers[index] != 'D')
            answer_labelD.setForeground(new Color(255, 0, 0));

        TimerTask pauseTask = new TimerTask() {
            @Override
            public void run() {
                answer_labelA.setForeground(new Color(25, 255, 0));
                answer_labelB.setForeground(new Color(25, 255, 0));
                answer_labelC.setForeground(new Color(25, 255, 0));
                answer_labelD.setForeground(new Color(25, 255, 0));

                seconds = 10;
                seconds_left.setText(String.valueOf(seconds));
                buttonA.setEnabled(true);
                buttonB.setEnabled(true);
                buttonC.setEnabled(true);
                buttonD.setEnabled(true);
                index++;
                nextQuestion();
            }
        };
        timer.schedule(pauseTask, 2000);
    }

    public void results() {
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);

        result = (int) ((correct_guesses / (double) total_questions) * 100);

        textfield.setText("RESULTS!");
        textarea.setText("");
        answer_labelA.setText("");
        answer_labelB.setText("");
        answer_labelC.setText("");
        answer_labelD.setText("");

        number_right = new Label("(" + correct_guesses + "/" + total_questions + ")");
        number_right.setBackground(new Color(25, 25, 25));
        number_right.setForeground(new Color(25, 255, 0));
        number_right.setFont(new Font("Ink Free", Font.BOLD, 50));
        number_right.setAlignment(Label.CENTER);

        percentage = new Label(result + "%");
        percentage.setBackground(new Color(25, 25, 25));
        percentage.setForeground(new Color(25, 255, 0));
        percentage.setFont(new Font("Ink Free", Font.BOLD, 50));
        percentage.setAlignment(Label.CENTER);

        // Create a panel for results
        Panel resultPanel = new Panel();
        resultPanel.setLayout(new BorderLayout());
        resultPanel.add(number_right, BorderLayout.NORTH);
        resultPanel.add(percentage, BorderLayout.SOUTH);

        // Clear existing components and add result panel
        removeAll();
        add(resultPanel, BorderLayout.CENTER);

        // Update the layout of the frame
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        new Quiz();
    }
}





