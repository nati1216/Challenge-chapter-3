# Chapter 3 Challenge: Branded Weather Widget

## Company Choice: EcoLife Solutions
**Industry:** Sustainable Living & Environmental Tech
**Mission:** Helping communities make environmentally-informed daily decisions.

---

## Part 1: Brand Analysis & Design

### 1. Color Palette Selection
*   **Primary: Cream/Light Green (#F1F8E9)** - Creates a soft, natural background that feels organic and welcoming, unlike harsh tech dark modes.
*   **Secondary: Forest Green (#2E7D32)** - Used for primary data (temperature) to represent plant life and vitality.
*   **Accent: Earth Brown (#8D6E63)** - Used for borders and secondary text to ground the design in "soil" tones.

### 2. Typography Strategy
*   **Headings (Georgia/Serif):** Serif fonts evoke tradition, nature, and storytelling. It feels more "human" and less "machine."
*   **Data/Body (Georgia/Serif):** Consistent use of serif fonts maintains the approachable, community-newsletter feel.

### 3. Layout Strategy
The layout prioritizes "Actionable Advice" for the community:
1.  **Top:** Community Selection (Friendly prompt).
2.  **Center:** Nature Status (Leaf visual, Garden tips).
3.  **Bottom:** Planning (Forecast).

---

## Part 2: Implementation Details

### Company-Specific Enhancements
*   **Gardening Tips:** Added a "Garden" indicator (e.g., "Mulch Now") to help users care for plants.
*   **Air Quality (AQI):** Prominently displayed to promote health and environmental awareness.
*   **Water Conservation:** Added tips on water usage (e.g., "Collect Rain") to align with sustainability goals.
*   **Shape:** A stylized Leaf polygon representing nature.
*   **Animation:** A "Sway" animation (RotateTransition) on the leaf, simulating a gentle breeze.

---

## Part 3: Reflection

### 1. Brand Alignment
The design reflects **EcoLife Solutions** by using a "Soft & Organic" UI. The rounded corners on buttons and text fields avoid the sharp aggression of tech designs, and the green/brown palette immediately signals "Sustainability" to the user.

### 2. CSS Architecture
External CSS was crucial. I completely changed the "feel" from a Cyberpunk City to a Community Garden just by swapping the CSS values (Background color, Font Family, Border Radius). The Java code structure remained largely the same, proving the flexibility of the design.

### 3. Integration Challenge
The challenge was selecting metrics that felt "helpful" rather than just "data." Instead of just showing "Humidity: 80%", I converted the logic to show "Water: Collect Rain," which fits the mission of helping users make informed decisions.

---

## How to Run
1.  Ensure JavaFX is configured in your library path.
2.  Compile `EcoLife_Solutions.java`.
3.  Ensure `style.css` is in the same directory.
4.  Run the application.

!Widget Screenshot
*(Note: Sketch logic is implemented directly in the BorderPane layout)*