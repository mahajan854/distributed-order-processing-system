import { BrowserRouter, Routes, Route } from "react-router-dom";


import Navbar from "./components/Navbar";


import Dashboard from "./pages/Dashboard";

import Products from "./pages/Products";

import Orders from "./pages/Orders";

import CreateOrder from "./pages/CreateOrder";



function App() {


    return (

        <BrowserRouter>


            <Navbar />


            <Routes>


                <Route path="/" element={<Dashboard />} />


                <Route path="/products" element={<Products />} />


                <Route path="/orders" element={<Orders />} />


                <Route path="/create-order" element={<CreateOrder />} />


            </Routes>


        </BrowserRouter>

    );

}


export default App;