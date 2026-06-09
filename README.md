# Drop Number Game - Multi-Linked List 🎮

A Java implementation of the classic "Drop Number" game, built entirely upon a custom **Multi-Linked List** data structure. This project demonstrates advanced memory management and algorithmic logic by strictly avoiding the use of standard arrays or built-in Java Collections. 

The system features a dynamic memory architecture where empty grid cells do not consume memory, and nodes are interconnected via multiple pointers.

## 🚀 Game Mechanics

* **Grid:** The game is played on a 7x5 grid.
* **Movement:** Tiles drop from the top and move in a single downward direction.
* **Merging Rules:** When two tiles with the same number collide, they merge into a single tile with double the value (e.g., two `2`s become `4`, two `16`s become `32`).
* **Objective:** Keep combining tiles to create increasingly larger numbers.
* **Game Over:** The game ends when no more moves are possible or a column becomes completely full.

## 🧠 Data Structure Architecture

The core of the application relies on a highly specialized `Node` class and a central `MultiLinkedList` manager.

### The `Node` Class
Each node dynamically stores its `value`, alongside its logical position (`row` and `col`) on the grid. Empty spaces are intentionally not stored to optimize memory.

To construct the multi-linked list, each node utilizes two distinct pointers:
* **`next` Pointer:** Establishes horizontal connections (left-to-right) across the columns. It specifically links only the "head" (topmost) nodes of each active column.
* **`down` Pointer:** Establishes vertical connections (top-to-bottom) within the same column, following the direction of gravity.

## ⚙️ Key Algorithms

To operate seamlessly without arrays, the following specific algorithms were designed:

* **`calculateDropRow`:** Determines exactly where a dropping tile will land without scanning the entire grid. It navigates horizontally via `next` pointers to find the target column, then traverses vertically via `down` pointers to calculate the topmost empty row.
* **`insertIntoColumn`:** Dynamically manages pointer disconnections and reconnections. If a newly dropped tile lands on top of an existing column (becoming the new head), the system retraces the horizontal `next` pointer from the previous column and re-attaches it to the new tile.
* **`queueMove` (Testing Engine):** A sequence of 30 test moves is managed through a unidirectional custom Queue built entirely out of `Node` objects, maintaining the strict "no-array" rule even for testing scenarios.

## 🖥️ Graphical User Interface (GUI)

As a bonus implementation, the game is fully visualized using the **Java Swing** library (`Graphics2D`). 
* The system dynamically renders the grid state after every move and merge action.
* Output is simultaneously logged to the console for deep-dive step tracking.

## 🛠️ Usage & Installation

1. Clone the repository:
   ```bash
   git clone [https://github.com/yourusername/drop-number-game.git](https://github.com/yourusername/drop-number-game.git)
