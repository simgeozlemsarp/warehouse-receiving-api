import { useState, useEffect } from 'react'
import ProductTable from './ProductTable'
import ReceiptTable from './ReceiptTable'
import ReceiptForm from './ReceiptForm'
import SummaryCards from './SummaryCards'

function App() {
  const [products, setProducts] = useState([])
  const [receipts, setReceipts] = useState([])
  const [error, setError] = useState('')

  function loadData() {
    fetch('/products')
      .then(response => response.json())
      .then(data => setProducts(data))
    fetch('/receipts')
      .then(response => response.json())
      .then(data => setReceipts(data))
  }

  useEffect(() => {
    loadData()
  }, [])

  async function approve(id) {
    setError('')
    const response = await fetch(`/receipts/${id}/approve`, { method: 'PUT' })
    if (!response.ok) {
      const body = await response.json()
      setError(body.error)
      return
    }
    loadData()
  }
  
    async function addReceipt(productId, quantity) {
    setError('')
    const response = await fetch('/receipts', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        productId: productId === '' ? null : Number(productId),
        quantity: Number(quantity),
      }),
    })
    if (!response.ok) {
      const body = await response.json()
      setError(body.error || Object.values(body).join(', '))
      return
    }
    loadData()
  }
  return (
    <div>
      <h1>Depo Mal Kabul</h1>
     {error && <p className="error">{error}</p>}
      <SummaryCards products={products} receipts={receipts} />
      <ProductTable products={products} />
      <ReceiptTable receipts={receipts} onApprove={approve} />
      <ReceiptForm products={products} onSave={addReceipt} />
    </div>
  )
}

export default App