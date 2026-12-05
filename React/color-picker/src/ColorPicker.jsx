import { useState } from "react";
import "./ColorPicker.css";

function ColorPicker() {
  const [selectedColor, setSelectedColor] = useState({ hex: null, name: null });
  const [focusedIndex, setFocusedIndex] = useState(null);

  const colors = [
    { name: "Red", hex: "#FF0000" },
    { name: "Green", hex: "#00FF00" },
    { name: "Blue", hex: "#0000FF" },
    { name: "Yellow", hex: "#FFFF00" },
    { name: "Cyan", hex: "#00FFFF" },
    { name: "Magenta", hex: "#FF00FF" },
  ];

  // Handle mouse click
  const handleClick = (color) => {
    setSelectedColor(color);
  };

  // Handle mouse enter
  const handleMouseEnter = (hex) => {
    setSelectedColor({ hex: hex, name: null });
  };

  // Handle mouse leave
  const handleMouseLeave = () => {
    setSelectedColor((previousColor) =>
      previousColor.name
        ? previousColor
        : { hex: null, name: null }
    );
  };

  // Handle keyboard focus
  const handleFocus = (index) => {
    setFocusedIndex(index);
  };

  // Handle focus loss
  const handleBlur = () => {
    setFocusedIndex(null);
  };

  // Handle keyboard events
  const handleKeyDown = (e, index) => {
    if (e.key === "Enter" || e.key === " ") {
      e.preventDefault();
      handleClick(colors[index]);
    }
  };

  return (
    <div className="color-picker">
      <h1>Color Picker</h1>
      <div className="color-list">
        {colors.map((color, index) => (
          <div
            key={index}
            className={`color-item ${focusedIndex === index ? 'focused' : ''}`}
            style={{ backgroundColor: color.hex }}
            onClick={() => handleClick(color)}
            onMouseEnter={() => handleMouseEnter(color.hex)}
            onMouseLeave={handleMouseLeave}
            onFocus={() => handleFocus(index)}
            onBlur={handleBlur}
            onKeyDown={(e) => handleKeyDown(e, index)}
            tabIndex={0}
          >
            {selectedColor.hex === color.hex && (
              <span className="color-code">{selectedColor.name || color.hex}</span>
            )}
          </div>
        ))}
      </div>
    </div>
  );
}

export default ColorPicker;