import { useState } from 'react'

function ReceiptForm({ products, onSave }) {
  const [productId, setProductId] = useState('')
  const [quantity, setQuantity] = useState('')

  function handleSubmit(event) {
    event.preventDefault()
    onSave(productId, quantity)
    setQuantity('')
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>Yeni koli</h2>
      <select value={productId} onChange={e => setProductId(e.target.value)}>
        <option value="">Ürün seç</option>
        {products.map(product => (
          <option key={product.id} value={product.id}>{product.name}</option>
        ))}
      </select>
      <input
        type="number"
        placeholder="Adet"
        value={quantity}
        onChange={e => setQuantity(e.target.value)}
      />
      <button type="submit">Kaydet</button>
    </form>
  )
}

export default ReceiptForm