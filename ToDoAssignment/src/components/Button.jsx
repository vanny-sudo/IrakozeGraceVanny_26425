function Button({ title, bgColor, onClick, style = {} }) {
  return (
    <button
      onClick={onClick}
      style={{
        backgroundColor: bgColor,
        color: "white",
        border: "none",
        padding: "8px 18px",
        borderRadius: "6px",
        cursor: "pointer",
        fontWeight: "bold",
        fontSize: "15px",
        ...style,
      }}
    >
      {title}
    </button>
  );
}

export default Button;
