import { describe,it,expect,vi } from 'vitest';
import { render,screen,fireEvent } from '@testing-library/react';
import Register from './Register';
import { AuthContext } from '../context/AuthContext';
import { MemoryRouter } from 'react-router-dom';
describe('Register form validation',()=>{it('shows a validation message for a short password',()=>{const value={register:vi.fn(),user:null};render(<MemoryRouter><AuthContext.Provider value={value}><Register/></AuthContext.Provider></MemoryRouter>);fireEvent.change(screen.getByLabelText(/Full name/i),{target:{value:'Test User'}});fireEvent.change(screen.getByLabelText(/Email/i),{target:{value:'test@example.com'}});fireEvent.change(screen.getByLabelText(/Password/i),{target:{value:'123'}});fireEvent.click(screen.getByRole('button',{name:/Create account/i}));expect(screen.getByText(/at least 8 characters/i)).toBeInTheDocument();});});
