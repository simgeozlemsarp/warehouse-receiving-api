import './SummaryCards.css'

function SummaryCards({ products, receipts }) {
  const totalStock = products.reduce((sum, p) => sum + p.stock, 0)
  const pendingCount = receipts.filter(r => r.status !== 'APPROVED').length

  return (
    <div className="cards">
      <div className="card">
        <span>Ürün çeşidi</span>
        <strong>{products.length}</strong>
      </div>
      <div className="card">
        <span>Toplam stok</span>
        <strong>{totalStock}</strong>
      </div>
      <div className="card warning">
        <span>Bekleyen koli</span>
        <strong>{pendingCount}</strong>
      </div>
    </div>
  )
}

export default SummaryCards