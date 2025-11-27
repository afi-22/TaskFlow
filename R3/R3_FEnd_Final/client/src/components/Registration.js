import React, { useState } from 'react';
import { Box, Button, TextField, MenuItem } from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';

const Registration = () => {
  const navigate = useNavigate();

  const [loading, setLoading] = useState(false);
  const [firstName, setFirstName] = useState('');
  const [lastName, setLastName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [securityQuestion, setSecurityQuestion] = useState('');
  const [securityAnswer, setSecurityAnswer] = useState(''); 
  const [error, setError] = useState('');

  const handleRegistration = async (e) => {
    e.preventDefault();
    setError('');

    if (!firstName || !lastName || !email || !password || !securityQuestion || !securityAnswer) {
      setError('Please fill in all fields');
      return;
    }

    setLoading(true);

    try {
      const response = await fetch('http://localhost:9015/users/register', {  //port may need change based on backend code
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          firstName,
          lastName,
          email,
          password,
          securityQuestion,
          securityAnswer,
        }),
      });

      if (!response.ok) {
        throw new Error('Registration failed. Please try again.');
      }

      const data = await response.json();
      setLoading(false);
      localStorage.setItem('token', data.token);
      navigate('/login'); // Redirect to the login page after successful registration
    } catch (error) {
      setLoading(false);
      setError(error.message);
      console.error('Registration failed:', error);
    }
  };

  const securityQuestions = [
    'What is your mother\'s maiden name?',
    'What city were you born in?',
    'What is your favorite book?',
    // Add more security questions as needed
  ];

  return (
    <>
      <Box component='form' sx={{ mt: 1 }} onSubmit={handleRegistration} noValidate>
        <TextField
          margin='normal'
          required
          fullWidth
          label='First Name'
          value={firstName}
          onChange={(e) => setFirstName(e.target.value)}
          disabled={loading}
        />
        <TextField
          margin='normal'
          required
          fullWidth
          label='Last Name'
          value={lastName}
          onChange={(e) => setLastName(e.target.value)}
          disabled={loading}
        />
        <TextField
          margin='normal'
          required
          fullWidth
          label='Email'
          type='email'
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          disabled={loading}
        />
        <TextField
          margin='normal'
          required
          fullWidth
          label='Password'
          type='password'
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          disabled={loading}
        />
        <TextField
          margin='normal'
          select
          required
          fullWidth
          label='Security Question'
          value={securityQuestion}
          onChange={(e) => setSecurityQuestion(e.target.value)}
          disabled={loading}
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
        disabled={loading}
      />
        {error && <p>{error}</p>}
        <Button
          sx={{ mt: 3, mb: 2 }}
          variant='contained'
          fullWidth
          color='primary'
          type='submit'
          disabled={loading}
        >
          {loading ? 'Registering...' : 'Register'}
        </Button>
      </Box>
      <Button component={Link} to='/login' sx={{ textTransform: 'none' }}>
        Already have an account? Login
      </Button>
    </>
  );
};

export default Registration;
