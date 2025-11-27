import React, { useState } from "react"; 
import { Box, Button, TextField,MenuItem } from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';

const ForgotPassword = () => {   

    const navigate = useNavigate();
    const [newpassword, setnewPassword] = useState("");  
    const [securityQuestion, setSecurityQuestion] = useState(""); 
    const [securityAnswer, setSecurityAnswer] = useState("");
    const [resp, setResp] = useState(""); 

    const handleUpdatePassword =  () => {

        if (!securityQuestion || !securityAnswer || !newpassword) {
            throw new Error('Please fill in all fields');
        }else{
            const passwordregex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/; 
            if (!passwordregex.test(newpassword)){
                alert(
                   "New Password must have a minimum length of 8 characters, at least 1 uppercase character, 1 lowercase character, 1 number, and 1 special character."
                ); 
            return; 
        } 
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
        navigate('/login'); //navigate to login after sucessfull update of password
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
    const securityQuestions = [
        'What is your mother\'s maiden name?',
        'What city were you born in?',
        'What is your favorite book?',
        // Add more security questions as needed
      ];

    return ( 

        <>
      <Box component='form' sx={{ mt: 1 }} onSubmit={handleUpdatePassword} noValidate>
      <TextField
          margin='normal'
          select
          required
          fullWidth
          label='Security Question'
          value={securityQuestion}
          onChange={(e) => setSecurityQuestion(e.target.value)}
        
        >
          {securityQuestions.map((question) => (
            <MenuItem key={question} value={question}>
              {question}
            </MenuItem>
          ))}
        </TextField>
        <TextField
        margin='normal'
        required
        fullWidth
        label='Security Answer'
        value={securityAnswer}
        onChange={(e) => setSecurityAnswer(e.target.value)}
    
      />
        <TextField
          margin='normal'
          required
          fullWidth
          label='Password'
          type='password'
          value={newpassword}
          onChange={(e) => setnewPassword(e.target.value)}
          
        />
        
        <Button
          sx={{ mt: 3, mb: 2 }}
          variant='contained'
          fullWidth
          color='primary'
          type='submit'
        >
          Update Password
        </Button>
      </Box>
    </>

        
    )
} 

export default ForgotPassword