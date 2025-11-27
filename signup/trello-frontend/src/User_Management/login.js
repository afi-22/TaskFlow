import React, { useState } from "react"; 
import "./login.css"  

const Login = () => {   
    const [loginemail, setloginemail] = useState(""); 
    const [loginpassword, setloginpassword] = useState("");         
    

    const handleLogin = ()=>{  
        //Checking to see if email and passsword is correct
        if(loginemail === "example@example.com" && loginpassword === "password"){
            //Success 
            console.log("Login Successful");
        } else {
            //Error message if incorrect 
            alert("Invalid email or password");
        }
        

    }; 

    return (  
        <div className="form">
               

                <div className="front">
                    <h1>Log in to your account</h1>
                    <input
                        type="text"
                        placeholder="Enter email"
                        value={loginemail}
                        onChange={(e) => setloginemail(e.target.value)}
                    />
                    <input
                        type="password"
                        placeholder="Enter your password"
                        value={loginpassword}
                        onChange={(e) => setloginpassword(e.target.value)}
                    />

                    <div className="signup-btn" onClick={handleLogin}>
                        Log In
                    </div>

                    <a href="login.js">Don't have an account? Sign Up</a>
                </div>
        </div>   

    )
} 
export default Login
