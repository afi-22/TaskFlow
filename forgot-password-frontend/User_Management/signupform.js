import React, { useState } from "react"; 
import "./signupform.css" 

const Signup = () => {   

    const [signupemail, setsignupEmail] = useState("");
    const [signuppassword, setsignupPassword] = useState("");  
     const [securityQuestion, setSecurityQuestion] = useState(""); 
    const [securityAnswer, setSecurityAnswer] = useState(""); 

    const handleSignup = async () => {
        //password validation 
        const passwordregex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/; 
        if (!passwordregex.test(signuppassword)){
            alert(
                "Password must have a minimum length of 8 characters, at least 1 uppercase character, 1 lowercase character, 1 number, and 1 special character."
            ); 
            return; 
        } 

        //This will save user data in order to send to the backend 
        const userdata = { 
            email: signupemail, 
            password: signuppassword, 
             securityQuestion, 
            securityAnswer,
        };   

        try {

            const response = await fetch("http://localhost:8056/user/save", {
                method: "POST",
                    headers: {
                    "Content-Type": "application/json",
                    },
                    body: JSON.stringify(userdata),
            });
            
            if (response.ok) {
                // User successfully signed up
                console.log("User signed up successfully");
                // Reset the form fields
                setsignupEmail("");
                setsignupPassword("");
                setSecurityAnswer("");
            } else {
                // Handle error response from the server
                const errorData = await response.json();
                console.log("Signup error:", errorData);
            } 
        }catch (error) {
            console.log("Signup error:", error);
        }
    };
            //console.log(userdata); 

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

        <div className="form-container">   
            <div className="form">
                <header> 
                    <h1> Trello </h1>
                </header>

                <div className="front"> 
                    <h1> Sign up for your account</h1>
                    <input type="text" 
                        placeholder="Enter email"  
                        value={signupemail} 
                        onChange={(e) => setsignupEmail(e.target.value)}
                    />  
                    <input type="password" 
                        placeholder="Enter a password"  
                        value={signuppassword} 
                        onChange={(e) => setsignupPassword(e.target.value)}
                    /> 

<select class="dropdown" name="security-question" onChange={(e) => setSecurityQuestion(e.target.value)}>
    <option class ="dropdown-content" value="">-- Select a security question --</option>
    <option class ="dropdown-content" value="school-name">What is your school name?</option>
    <option class ="dropdown-content" value="pet-name">What is your first pet's name?</option>
    <option class ="dropdown-content" value="favorite-country">Which country is your favorite?</option>
  </select>

                    <input type="text" 
                        placeholder="Security Answer"  
                        value={securityAnswer} 
                        onChange={(e) => setSecurityAnswer(e.target.value)}
                    /> 
                
                    <div className="signup-btn" onClick={handleSignup}> Sign Up</div>

                    <a href="url"> Already have an account? Log In
                    </a>  

                    

                
                </div>        
            </div>     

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

                    <a href="url">Don't have an account? Sign Up</a>
                    <a href="forgot">Forgot Password</a> 
                </div>
            </div>
        </div>   

    )
} 

export default Signup
