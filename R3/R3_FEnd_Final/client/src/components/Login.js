import React, { useState } from 'react';
import { Box, Button, TextField } from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';
import axios from 'axios';

const Login = () => {
  const navigate = useNavigate();

  const [loading, setLoading] = useState(false);
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');


  const handleLogin = async (e) => {
    e.preventDefault();
    setError('');

    if (!email || !password) {
      setError('Please fill in all fields');
      return;
    }

    setLoading(true);

    try {
      const response = await axios.post('http://localhost:9015/users/login', { //port may need change based on backend code
        email,
        password,
      });

      setLoading(false);
      localStorage.setItem('token', response.data.token);
      navigate('/workspace');
    } catch (error) {
      setLoading(false);
      setError('Invalid email or password. Please try again.');
      console.error('Login failed:', error.message);
    }
  };

  return (
    <>
      <Box component='form' sx={{ mt: 1 }} onSubmit={handleLogin} noValidate>
        <TextField
          margin='normal'
          required
          fullWidth
          id='email'
          label='Email'
          name='email'
          type='email'
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          disabled={loading}
        />
        <TextField
          margin='normal'
          required
          fullWidth
          id='password'
          label='Password'
          name='password'
          type='password'
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          disabled={loading}
        />
        {error && <p>{error}</p>}
        <Button
          sx={{ mt: 3, mb: 2 }}
          variant='outlined'
          fullWidth
          color='primary'
          type='submit'
          disabled={loading}
        >
          {loading ? 'Logging in...' : 'Login'}
        </Button>
      </Box>
      <Button component={Link} to='/registration' sx={{ textTransform: 'none' }}>
        Don't have an account? Register
      </Button>
      <Button component={Link} to='/forgot' sx={{ textTransform: 'none' }}>
        Forgot Password?
      </Button>
    </>
  );
};

export default Login;
