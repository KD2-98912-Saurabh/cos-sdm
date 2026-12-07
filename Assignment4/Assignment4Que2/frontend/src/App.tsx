import { Route, Routes } from "react-router"
import SigninPage from "./pages/SigninPage"
import SignupPage from "./pages/SignupPage"
import HomePage from "./pages/HomePage"
import FoodMenuPage from "./pages/FoodMenuPage"
import CartPage from "./pages/CartPage"
import OrdersPage from "./pages/OrdersPage"
import ProfilePage from "./pages/ProfilePage"
import { ToastContainer } from "react-toastify"

function App() {
  return (
    <div>
      <Routes>
        <Route path="/" element={<SigninPage />} />
        <Route path="/signup" element={<SignupPage />} />
        <Route path="/home" element={<HomePage />} />
        <Route path="/food" element={<FoodMenuPage />} />
        <Route path="/cart" element={<CartPage />} />
        <Route path="/orders" element={<OrdersPage />} />
        <Route path="/profile" element={<ProfilePage />} />
      </Routes>

      <ToastContainer />
    </div>
  )
}

export default App
