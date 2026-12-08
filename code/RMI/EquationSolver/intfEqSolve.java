package RMI.EquationSolver;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface intfEqSolve extends Remote {

    int solveEq1(int a, int b) throws RemoteException;

    int solveEq2(int a, int b) throws RemoteException;

    int solveEq3(int a, int b) throws RemoteException;

    int solveEq4(int a, int b) throws RemoteException;
}
// To implement Equation solver using Datagram. The client should provide an
// equation to the Server through an interface.The server will solve the
// expression given by the client. (a-b)2 = a2 –2ab + b2; If a = 5 and b = 2
// then return value = 52 – 2.5.2 +22 = 9.