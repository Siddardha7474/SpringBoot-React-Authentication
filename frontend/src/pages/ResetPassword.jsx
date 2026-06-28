import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function ResetPassword() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    email: "",
    newPassword: "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleReset = async (e) => {
    e.preventDefault();

    try {
      const response = await API.post("/reset-password", formData);

      alert(response.data);

      navigate("/");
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
      <h2>Reset Password</h2>

      <form onSubmit={handleReset}>
        <input
          type="email"
          name="email"
          placeholder="Enter Email"
          value={formData.email}
          onChange={handleChange}
          required
        />

        <br />
        <br />

        <input
          type="password"
          name="newPassword"
          placeholder="Enter New Password"
          value={formData.newPassword}
          onChange={handleChange}
          required
        />

        <br />
        <br />

        <button type="submit">Reset Password</button>
      </form>
    </div>
  );
}

export default ResetPassword;