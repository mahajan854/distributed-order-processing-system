import { Link } from "react-router-dom";


function Navbar() {


    return (

        <nav className="navbar navbar-expand-lg navbar-dark bg-primary px-4">


            <h3 className="navbar-brand">

                Distributed Order System

            </h3>



            <div className="ms-auto">


                <Link className="btn btn-outline-light mx-2" to="/">

                    Dashboard

                </Link>



                <Link className="btn btn-outline-light mx-2" to="/products">

                    Products

                </Link>



                <Link className="btn btn-outline-light mx-2" to="/orders">

                    Orders

                </Link>



                <Link className="btn btn-light mx-2" to="/create-order">

                    Create Order

                </Link>


            </div>


        </nav>

    );

}


export default Navbar;