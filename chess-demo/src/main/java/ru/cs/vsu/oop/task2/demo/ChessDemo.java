package ru.cs.vsu.oop.task2.demo;

import ru.cs.vsu.oop.task2.plotnikov_m.*;

import java.util.List;
import java.util.Scanner;

public class ChessDemo {
    public static void main(String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);
        
        printWelcome();
        
        while (!game.isGameOver()) {
            printBoard(game.getBoard());
            System.out.println("Ход игрока: " + (game.getCurrentPlayer() == Color.WHITE ? "БЕЛЫЕ" : "ЧЕРНЫЕ"));
            System.out.println();
            System.out.println("Команды:");
            System.out.println("  - ход: q1 r1 q2 r2 (например: 0 -4 0 -3)");
            System.out.println("  - возможные ходы: moves q r (например: moves 0 -4)");
            System.out.println("  - помощь: help");
            System.out.println("  - выход: exit");
            System.out.flush();
            System.out.print("\nВведите команду: ");
            System.out.flush();
            
            String input = null;
            try {
                if (!scanner.hasNextLine()) {
                    System.out.println("Нет ввода. Завершение...");
                    break;
                }
                input = scanner.nextLine();
                if (input == null) {
                    System.out.println("Ввод пустой. Завершение...");
                    break;
                }
                input = input.trim();
            } catch (Exception e) {
                System.out.println("Ошибка чтения ввода: " + e.getMessage());
                break;
            }
            
            if (input.isEmpty()) {
                System.out.println("Введите команду!");
                continue;
            }
            
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Игра прервана.");
                break;
            }
            
            if (input.equalsIgnoreCase("help")) {
                printHelp();
                continue;
            }
            
            if (input.startsWith("moves ")) {
                String[] parts = input.substring(6).trim().split("\\s+");
                if (parts.length == 2) {
                    try {
                        int q = Integer.parseInt(parts[0]);
                        int r = Integer.parseInt(parts[1]);
                        showPossibleMoves(game, q, r);
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: введите числа! Формат: moves q r");
                    }
                } else {
                    System.out.println("Неверный формат! Используйте: moves q r");
                }
                continue;
            }
            
            String[] parts = input.split("\\s+");
            if (parts.length != 4) {
                System.out.println("Неверный формат! Используйте: q1 r1 q2 r2");
                System.out.println("Пример: 0 -4 0 -3");
                continue;
            }
            
            try {
                int q1 = Integer.parseInt(parts[0]);
                int r1 = Integer.parseInt(parts[1]);
                int q2 = Integer.parseInt(parts[2]);
                int r2 = Integer.parseInt(parts[3]);
                
                HexCoordinate from = new HexCoordinate(q1, r1);
                HexCoordinate to = new HexCoordinate(q2, r2);
                
                Piece piece = game.getBoard().getPiece(from);
                if (piece == null) {
                    System.out.println("На позиции (" + q1 + ", " + r1 + ") нет фигуры!");
                    continue;
                }
                
                if (piece.getColor() != game.getCurrentPlayer()) {
                    System.out.println("Это не ваша фигура! Ходят " + 
                        (game.getCurrentPlayer() == Color.WHITE ? "БЕЛЫЕ" : "ЧЕРНЫЕ"));
                    continue;
                }
                
                if (game.makeMove(from, to)) {
                    System.out.println("✓ Ход выполнен успешно!");
                } else {
                    System.out.println("✗ Неверный ход! Используйте 'moves " + q1 + " " + r1 + "' для просмотра возможных ходов.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите числа!");
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println();
        }
        
        if (game.isGameOver()) {
            printBoard(game.getBoard());
            System.out.println("=== ИГРА ОКОНЧЕНА ===");
        }
        
        scanner.close();
    }
    
    private static void printWelcome() {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║   ШЕСТИУГОЛЬНЫЕ ШАХМАТЫ ГЛИНСКОГО            ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Обозначения фигур:");
        System.out.println("  БЕЛЫЕ: K-король, Q-ферзь, R-ладья, B-слон, N-конь, P-пешка");
        System.out.println("  ЧЕРНЫЕ: k-король, q-ферзь, r-ладья, b-слон, n-конь, p-пешка");
        System.out.println();
        System.out.println("Формат хода: q1 r1 q2 r2");
        System.out.println("  q1, r1 - координаты фигуры (откуда)");
        System.out.println("  q2, r2 - координаты цели (куда)");
        System.out.println();
        System.out.println("Примеры начальных ходов для белых:");
        System.out.println("  Пешка: 0 -4 0 -3  или  -1 -4 -1 -3");
        System.out.println("  Конь:  -4 -5 -2 -4");
        System.out.println();
    }
    
    private static void printHelp() {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("ПОМОЩЬ");
        System.out.println("════════════════════════════════════════════════");
        System.out.println("Ход: q1 r1 q2 r2");
        System.out.println("  Переместить фигуру с (q1, r1) на (q2, r2)");
        System.out.println();
        System.out.println("moves q r");
        System.out.println("  Показать все возможные ходы для фигуры на (q, r)");
        System.out.println();
        System.out.println("help");
        System.out.println("  Показать эту справку");
        System.out.println();
        System.out.println("exit");
        System.out.println("  Выйти из игры");
        System.out.println("════════════════════════════════════════════════\n");
    }
    
    private static void showPossibleMoves(Game game, int q, int r) {
        HexCoordinate coord = new HexCoordinate(q, r);
        Piece piece = game.getBoard().getPiece(coord);
        
        if (piece == null) {
            System.out.println("На позиции (" + q + ", " + r + ") нет фигуры!");
            return;
        }
        
        if (piece.getColor() != game.getCurrentPlayer()) {
            System.out.println("Это не ваша фигура! Ходят " + 
                (game.getCurrentPlayer() == Color.WHITE ? "БЕЛЫЕ" : "ЧЕРНЫЕ"));
            return;
        }
        
        List<HexCoordinate> moves = piece.getPossibleMoves(game.getBoard());
        System.out.println("Фигура " + piece.getSymbol() + " на (" + q + ", " + r + ") может пойти:");
        
        if (moves.isEmpty()) {
            System.out.println("  Нет возможных ходов");
        } else {
            for (HexCoordinate move : moves) {
                System.out.print("  (" + move.getQ() + ", " + move.getR() + ")");
                Piece target = game.getBoard().getPiece(move);
                if (target != null) {
                    System.out.print(" - взять " + target.getSymbol());
                }
                System.out.println();
            }
        }
        System.out.println();
    }
    
    private static void printBoard(Board board) {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("                    ДОСКА");
        System.out.println("════════════════════════════════════════════════");
        
        for (int r = 5; r >= -5; r--) {
            System.out.printf("r=%2d  ", r);
            
            int spaces = Math.abs(r);
            for (int i = 0; i < spaces; i++) {
                System.out.print("  ");
            }
            
            int qStart = Math.max(-5, -r - 5);
            int qEnd = Math.min(5, -r + 5);
            
            for (int q = qStart; q <= qEnd; q++) {
                HexCoordinate coord = new HexCoordinate(q, r);
                Piece piece = board.getPiece(coord);
                if (piece != null) {
                    System.out.print(" " + piece.getSymbol() + " ");
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
        
        System.out.print("      ");
        for (int q = -5; q <= 5; q++) {
            System.out.printf("%3d", q);
        }
        System.out.println("  (q)");
        System.out.println();
    }
}

