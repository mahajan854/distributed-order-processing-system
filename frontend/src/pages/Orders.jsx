import { useEffect, useState } from "react";

import api from "../api/api";


function Orders() {


    const [orders,setOrders]=useState([]);


    const loadOrders = () => {

        api.get("/orders")
        .then(response=>{

            setOrders(response.data.content);

        });

    };


    useEffect(()=>{

        loadOrders();

    },[]);



    return (

        <div className="container mt-5">


            <h2>Order History</h2>


            <table className="table table-bordered table-hover mt-4">


                <thead className="table-dark">

                    <tr>

                        <th>Order Id</th>

                        <th>User Id</th>

                        <th>Product Id</th>

                        <th>Quantity</th>

                        <th>Status</th>

                    </tr>

                </thead>



                <tbody>


                {

                    orders.map(order=>(


                    <tr key={order.id}>


                        <td>{order.id}</td>


                        <td>{order.userId}</td>


                        <td>{order.productId}</td>


                        <td>{order.quantity}</td>


                        <td>


                        <span className={
                            order.status==="FAILED"
                            ?
                            "badge bg-danger"
                            :
                            "badge bg-success"
                        }>

                            {order.status}

                        </span>


                        </td>


                    </tr>


                    ))

                }


                </tbody>


            </table>


        </div>

    );

}


export default Orders;