import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe
{
    int boardWidth=600, boardHeight=650;

    JFrame frame = new JFrame("Tic-Tac-Toe");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton[][] board = new JButton[3][3];//2d array to track buttons on board
    String playerX = "X", playerO = "O";
    String currentPlayer = playerX;

    boolean gameOver = false;
    int turns=0;

    TicTacToe()
    {
        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);//sets window size
        frame.setLocationRelativeTo(null);//centers screen
        frame.setResizable(false);//not resizable
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//pressing cross button closes app
        frame.setLayout(new BorderLayout());

        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font ("Arial", Font.BOLD, 50));//Arial Bold with font size 50
        textLabel.setHorizontalAlignment(JLabel.CENTER);//centre aligns text
        textLabel.setText("TIC-TAC-TOE");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);//positions textPanel at the top of window, without NORTH, it places textPanel at the centre

        boardPanel.setLayout(new GridLayout(3,3));//creates new 3x3 grid
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel);

        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                JButton tile = new JButton();
                board[i][j] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e)
                    {
                        if (gameOver)
                            return;
                        JButton tile = (JButton)e.getSource();//since we know action is from a button, therefore type cast it to JButton
                        if (tile.getText()=="")//to avoid overwrite
                        {
                            tile.setText(currentPlayer);
                            turns++;
                            winner();
                            if (!gameOver)
                            {
                                currentPlayer = currentPlayer == playerX ? playerO : playerX;//ternary operator to alternate players
                                textLabel.setText(currentPlayer+"'s turn: ");
                            }
                        }
                    }
                });
            }
        }
    }

    void winner()
    {
        //horizontal
        for (int i=0;i<3;i++)
        {
            if (board[i][0].getText()=="")
                continue;
            if (board[i][0].getText() == board[i][1].getText() && board[i][0].getText() == board[i][2].getText())
            {
                for (int k=0;k<3;k++)
                {
                    setWinner(board[i][k]);
                }
                gameOver = true;//game is over
                return;
            }
        }

        //vertical
        for (int j=0;j<3;j++)
        {
            if (board[0][j].getText()=="")
                continue;
            if (board[0][j].getText() == board[1][j].getText() && board[0][j].getText() == board[2][j].getText())
            {
                for (int k=0;k<3;k++)
                {
                    setWinner(board[k][j]);
                }
                gameOver = true;
                return;
            }
        }

        //diagonal
        if (board[0][0].getText() == board[1][1].getText() && board[0][0].getText() == board[2][2].getText() && board[0][0].getText() != "")
        {
            for (int i=0;i<3;i++)
            {
                setWinner(board[i][i]);
            }
            gameOver = true;
            return;
        }

        //anti-diagonal
        if (board[2][0].getText() == board[1][1].getText() && board[2][0].getText() == board[2][0].getText() && board[2][0].getText() != "")
        {
            for (int i=0;i<3;i++)
            {
                setWinner(board[i][2-i]);
            }
            gameOver = true;
            return;
        }

        if (turns == 9)
        {
            for (int i=0;i<3;i++)
            {
                for (int j=0;j<3;j++)
                {
                    tied(board[i][j]);
                }
            }
            gameOver = true;
            return;
        }
    }

    void setWinner(JButton tile)
    {
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
        textLabel.setText(currentPlayer+" wins!!");
    }

    void tied(JButton tile)
    {
        tile.setForeground(Color.orange);
        textLabel.setText("Tied!!");
    }
}
//add restart button