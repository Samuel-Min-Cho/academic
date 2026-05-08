# LikeBitcoin
- A p2p decentralized network application with simplified bitcoin blockchain mechanism 
- Used VENV to avoid the conflicts amoung dependencies 
- p2p_local has much more detail explanation in its src  

## Backend 
### System Flow 
#### /transaction 
    1) Server recieves  
    2) tx_data["peer"] = random.choice(["node1", "node2"])
    3) kafka_producer.send (tx_data) 
        - await self.producer.send_and_wait (topic, json.dumps(tx).encode())
        - Node: 
            - kafka_consumer.start_kafka_consumer( ) 
                - blockchain.add_transaction(tx)
                - block = blockchain.creat_block()
                - await block_callback (block) = handle_block(block)
            - handle_block(block):
                - db.save_transaction(tx): calculation is done 
                - grpc_client.send_block_to_peer
                    - response = await stub.BroadcastBlock(block_proto) 
                    - grpc_server.BroadcastBlock 
                        - result = self.blockchain.add_block_from_peer () 
    4) chain = await get_chain_via_grpc(peer)
        - response = await stub.RequestChain(blockchain_pb2.Empty))
            - chain = self.blockchain.get_full_chain
            - blocks.append (pb2.Block( ))
            - return pb2.Chain(blocks=blocks)
    5) return result back to frontend 

    
### server.py: faspAPI addr setup 
    1) kafka producer: topic = transactions + db connection
    2) cors middleware config
    3) grpc config: stub = index + timestamp + previous_hash + hash + transaction history 
    4) FastAPI 
        - Reset 
            - drop tables + create tables + init wallets 
            - stub.ResetChain(.empty) 
        - Transaction 
            - send to kafka_producer 
            - processor = random.choice (node1 || node2) 
            - recieve updated transaction info from the processing node via grpc asynchronously 

### node.py 
    1) db connection (wait_for_wallets_init)
        - conn = wait asyncpg.connect( ) 
        - await conn.fetch (addr, balance)
    2) grpc.server.server(blockchain, port) 
        - server = grpc.aio.server()
        - pb2_grpc.add_BlockchainServiceServicer_to_server
        - server.add_port
        - server.start()   
        - server.Requestchain
    3) kafka_consumer 
        - handle_block
            - db.save_transaction 
            - grpc_client.send_block_to_peer 
                - stub = blockchain_pb2_grpc.Blockchain ServiceSTub 
                - block_proto = blockchain_pb2.Block 
                - await stub.BroadcastBlock(block_proto) 

### db.py 
    - connect / disconnect  
    - drop / create table 
    - init wallets
    - save_transaction
    - get_wallet_balances 
    - get_transaction_history

### blockchain.py
- class block:   
    - init: index / time / transaction / previous_hash
    - caluclate_hash:
        - hashlib.sha256(block_string).hexdigest()
- class blockchain:
    - init:
        - chain = self.create_genesis_block()
        - pending_transaction [] 
    - create_genesis_block
    - get_latest_block
    - add_transaction: pending_transaction.append
    - reset_chain
    - create_block: chain.append(new_block) + pending_transaction = []
    - add_block_from_peer
    - validate_new_block 
        - previous_index + 1 != new_block.index
        - previous_hash != new_block.previous_hash
        - new_block.hash != new_block.calculate_hash
    - get_full_chain

### kafka + zookeeper 
    - publish transactions 
    - nodes sub transactions 

### grpc
    - .proto 
        - pb2.py: Message classess
        - pb2_grpc.py: service stubs (client) & servicers (server)
    - async communication 
    - 1 server communicating with 2 clients 
    

## Frontend 
### React + vita
    - auto reload upon changing codes  
    - main.jsx -> App.jsx 
    
#### App.jsx
1) handleSubmit 
    - const res = awiat fetch ("http://localhost:8000/transaction)
    - cont data = await res.json()
2) handleReset
    - const res = await fecth("http://localhost:8000/reset")
    - cont data = await res.json()


## Cloud 
1) Azure Web APP 
    - Nginx  
2) Azure Kubernetes Services 
    - 6 services/deployments 

