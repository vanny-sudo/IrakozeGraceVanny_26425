import { useState } from "react";
import Button from "./Button";

function Todo() {
  const [todos, setTodos] = useState([]);
  const [input, setInput] = useState("");

  function addTodo() {
    if (!input.trim()) return;
    setTodos([...todos, { id: Date.now(), text: input, completed: false }]);
    setInput("");
  }

  function toggleTodo(id) {
    setTodos(todos.map((t) => (t.id === id ? { ...t, completed: !t.completed } : t)));
  }

  function deleteTodo(id) {
    setTodos(todos.filter((t) => t.id !== id));
  }

  const completedCount = todos.filter((t) => t.completed).length;

  return (
    <div style={{
      background: "#fff",
      borderRadius: "16px",
      padding: "32px",
      width: "440px",
      boxShadow: "0 8px 32px rgba(0,0,0,0.18)",
    }}>
      {/* Header banner */}
      <div style={{
        background: "#1e6be6",
        borderRadius: "10px",
        padding: "28px 20px",
        textAlign: "center",
        marginBottom: "24px",
      }}>
        <h1 style={{
          color: "#fff",
          fontSize: "2.4rem",
          fontWeight: "900",
          letterSpacing: "2px",
          lineHeight: 1.2,
          textTransform: "uppercase",
        }}>
          REACT TODO LIST{" "}
          <span style={{
            display: "inline-block",
            background: "#4caf50",
            borderRadius: "8px",
            padding: "2px 8px",
            fontSize: "2rem",
            verticalAlign: "middle",
          }}>✔</span>
        </h1>
      </div>

      {/* Input row */}
      <div style={{ display: "flex", marginBottom: "12px" }}>
        <input
          type="text"
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onKeyDown={(e) => e.key === "Enter" && addTodo()}
          placeholder="Add a new todo"
          style={{
            flex: 1,
            padding: "10px 14px",
            fontSize: "15px",
            border: "1.5px solid #ddd",
            borderRadius: "6px 0 0 6px",
            outline: "none",
          }}
        />
        <Button
          title="Add"
          bgColor="#1e6be6"
          onClick={addTodo}
          style={{ borderRadius: "0 6px 6px 0", padding: "10px 22px" }}
        />
      </div>

      {/* Todo list */}
      <ul style={{ listStyle: "none", padding: 0, marginBottom: "10px" }}>
        {todos.map((todo) => (
          <li key={todo.id} style={{
            display: "flex",
            alignItems: "center",
            border: "1.5px solid #ddd",
            borderRadius: "6px",
            padding: "10px 12px",
            marginBottom: "8px",
          }}>
            <input
              type="checkbox"
              checked={todo.completed}
              onChange={() => toggleTodo(todo.id)}
              style={{ width: "18px", height: "18px", cursor: "pointer", marginRight: "12px", accentColor: "#1e6be6" }}
            />
            <span style={{
              flex: 1,
              textAlign: "center",
              fontSize: "15px",
              textDecoration: todo.completed ? "line-through" : "none",
              color: todo.completed ? "#aaa" : "#222",
            }}>
              {todo.text}
            </span>
            <button
              onClick={() => deleteTodo(todo.id)}
              style={{
                background: "none",
                border: "none",
                cursor: "pointer",
                color: "#e53935",
                fontSize: "20px",
                lineHeight: 1,
                padding: "0 4px",
              }}
            >✕</button>
          </li>
        ))}
      </ul>

      {/* Counter */}
      {todos.length > 0 && (
        <p style={{ textAlign: "center", color: "#555", fontSize: "14px" }}>
          {completedCount} / {todos.length} completed
        </p>
      )}
    </div>
  );
}

export default Todo;
