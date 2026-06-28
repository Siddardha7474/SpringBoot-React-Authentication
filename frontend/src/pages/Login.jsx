import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import API from "../services/api";

function Login() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    email: "",
    password: "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const response = await API.post("/login", formData);

      console.log("Login Response:", response.data);

      // Save JWT token
      localStorage.setItem("token", response.data);

      alert("Login Successful");

      navigate("/dashboard");
    } catch (err) {
      console.error("========== LOGIN ERROR ==========");
      console.error(err);

      if (err.response) {
        console.error("Status:", err.response.status);
        console.error("Response:", err.response.data);

        alert(err.response.data);
      } else if (err.request) {
        console.error("No response received:", err.request);

        alert("Cannot connect to Spring Boot Server.");
      } else {
        console.error("Error:", err.message);

        alert(err.message);
      }
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "100px" }}>
      <h2>Login</h2>

      <form onSubmit={handleLogin}>
        <input
          type="email"
          name="email"
          placeholder="Email"
          value={formData.email}
          onChange={handleChange}
          required
        />

        <br />
        <br />

        <input
          type="password"
          name="password"
          placeholder="Password"
          value={formData.password}
          onChange={handleChange}
          required
        />

        <br />
        <br />

        <button type="submit">Login</button>
      </form>

      <br />

      <Link to="/register">Register</Link>

      <br />
      <br />

      <Link to="/forgot-password">Forgot Password?</Link>
    </div>
  );
}

export default Login;