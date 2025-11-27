import React, { useState } from "react"; 
import "./signupform.css" 

const ForgotPassword = () => {   

    
    const [newpassword, setnewPassword] = useState("");  
    const [securityQuestion, setSecurityQuestion] = useState(""); 
    const [securityAnswer, setSecurityAnswer] = useState("");
    const [resp, setResp] = useState(""); 

    const handleUpdatePassword =  () => {
        //password validation 
        const passwordregex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/; 
        if (!passwordregex.test(newpassword)){
            alert(
                "New Password must have a minimum length of 8 characters, at least 1 uppercase character, 1 lowercase character, 1 number, and 1 special character."
            ); 
            return; 
        } 

        //This will save user data in order to send to the backend 
        const userdata = {  
            newpassword, 
            securityQuestion, 
            securityAnswer,
        }; 
        console.log(userdata);

    const response = fetch("http://localhost:8056/user/forgot", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(userdata),
  })
    .then((response) => {
      if (response.ok) {
        // Success, handle the response here if needed
        setResp("Updated Password sucessfully");
      } else {
        // Error handling
        throw new Error("Failed to update password");
      }
    })
    .catch((error) => {
      // Error handling
      console.error(error);
      alert("Failed to update password");
    });
    };

    const writeresponse = () => {
     return (<p>{resp}</p>);
    }

    return ( 

        <div>  
            
            <div className="front"> 
                <h1> Update your password</h1>
                

  <select class= "dropdown" onChange={(e) => setSecurityQuestion(e.target.value)}name="security-question">
    <option class = "dropdown-content" value= "">-- Select the security question you selected during login --</option>
    <option class = "dropdown-content" value= "school-name">What is your school name?</option>
    <option class = "dropdown-content" value= "pet-name">What is your first pet's name?</option>
    <option class = "dropdown-content" value= "favorite-country">Which country is your favorite?</option>
  </select>

            

                <input type="text" 
                    placeholder="Security Answer"  
                    value={securityAnswer} 
                    onChange={(e) => setSecurityAnswer(e.target.value)}
                /> 
                <input type="password" 
                    placeholder="Enter a new password"  
                    value={newpassword} 
                    onChange={(e) => setnewPassword(e.target.value)}
                /> 
            
                <div className="signup-btn" onClick={() => { handleUpdatePassword(); writeresponse(); }}>Update Password</div>
                

        

                

            
            </div>  
        </div>    

    )
} 

export default ForgotPassword