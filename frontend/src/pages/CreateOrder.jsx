import { useState } from "react";

import api from "../api/api";


function CreateOrder() {


    const [order, setOrder] = useState({

        userId:"",
        productId:"",
        quantity:""

    });


    const createOrder = () => {


        api.post("/orders", order)
            .then(() => {

                alert("Order created successfully");

            });


    };



    return (

        <div className="container mt-5">


            <div className="card shadow p-4">


                <h2>

                    Create Order

                </h2>



                <input

                    className="form-control mt-3"

                    placeholder="User Id"

                    onChange={(e)=>

                        setOrder({

                            ...order,
                            userId:e.target.value

                        })

                    }

                />



                <input

                    className="form-control mt-3"

                    placeholder="Product Id"

                    onChange={(e)=>

                        setOrder({

                            ...order,
                            productId:e.target.value

                        })

                    }

                />




                <input

                    className="form-control mt-3"

                    placeholder="Quantity"

                    onChange={(e)=>

                        setOrder({

                            ...order,
                            quantity:e.target.value

                        })

                    }

                />



                <button

                    className="btn btn-primary mt-4"

                    onClick={createOrder}

                >

                    Place Order

                </button>


            </div>


        </div>


    );

}


export default CreateOrder;