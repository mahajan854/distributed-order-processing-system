import { useEffect, useState } from "react";

import api from "../api/api";


function Dashboard() {


    const [data, setData] = useState({

        totalOrders: 0,
        pendingOrders: 0,
        failedOrders: 0,
        totalRevenue: 0

    });



    useEffect(() => {


        api.get("/dashboard")
            .then(response => {

                setData(response.data);

            })
            .catch(error => {

                console.log(error);

            });


    }, []);




    return (

        <div className="container mt-5">


            <h2 className="mb-4">

                Order Dashboard

            </h2>


            <div className="row">



                <div className="col-md-3">

                    <div className="card shadow text-center p-4">

                        <h5>Total Orders</h5>

                        <h2>{data.totalOrders}</h2>

                    </div>

                </div>




                <div className="col-md-3">

                    <div className="card shadow text-center p-4">

                        <h5>Pending</h5>

                        <h2>{data.pendingOrders}</h2>

                    </div>

                </div>





                <div className="col-md-3">

                    <div className="card shadow text-center p-4">

                        <h5>Failed</h5>

                        <h2>{data.failedOrders}</h2>

                    </div>

                </div>





                <div className="col-md-3">

                    <div className="card shadow text-center p-4">

                        <h5>Revenue</h5>

                        <h2>₹ {data.totalRevenue}</h2>

                    </div>

                </div>



            </div>


        </div>


    );

}


export default Dashboard;