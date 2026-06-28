import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function ForgotPassword() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const response = await API.post("/forgot-password", {
        email,
      });

      alert(response.data);

      navigate("/verify-reset-otp");
    } catch (err) {
      if (err.response) {
        alert(err.response.data);
      } else {
        alert("Cannot connect to Spring Boot Server.");
      }
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "100px" }}>
      <h2>Forgot Password</h2>

      <form onSubmit={handleSubmit}>
        <input
          type="email"
          placeholder="Enter Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <br />
        <br />

        <button type="submit">Send OTP</button>
      </form>
    </div>
  );
}

export default ForgotPassword;