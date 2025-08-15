#!/bin/bash

#Start the server in the background
echo "Starting server..."
java -cp bin assignment1.CalculatorServer &
SERVER_PID=$!
sleep 2

#Run clients sequentially
echo "Running Client 1..."
java -cp bin assignment1.CalculatorClient < tests/client1_test.txt

echo "Running Client 2..."
java -cp bin assignment1.CalculatorClient < tests/client2_test.txt

echo "Running Client 3..."
java -cp bin assignment1.CalculatorClient < tests/client3_test.txt

echo "Running Client 4..."
java -cp bin assignment1.CalculatorClient < tests/client4_test.txt

#Stop the server
echo "Stopping server..."
kill $SERVER_PID
wait $SERVER_PID 2>/dev/null

echo "All clients finished."