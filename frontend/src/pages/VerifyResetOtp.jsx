import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function VerifyResetOtp() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    email: "",
    otp: "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleVerify = async (e) => {
    e.preventDefault();

    try {
      const response = await API.post("/verify-reset-otp", formData);

      alert(response.data);

      navigate("/reset-password");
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
      <h2>Verify Reset OTP</h2>

      <form onSubmit={handleVerify}>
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
          type="text"
          name="otp"
          placeholder="Enter OTP"
          value={formData.otp}
          onChange={handleChange}
          required
        />

        <br />
        <br />

        <button type="submit">Verify OTP</button>
      </form>
    </div>
  );
}

export default VerifyResetOtp;