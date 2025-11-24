package com.morde.githubrepoexplorerr.viewModel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.morde.githubrepoexplorerr.R
import com.morde.githubrepoexplorerr.model.RepoInfo

class FirstFragmentAdapter : RecyclerView.Adapter<FirstFragmentAdapter.ViewHolder>() {

    private val items = mutableListOf<RepoInfo>()

    fun submitList(newItems: List<RepoInfo>){
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val repoName: TextView = view.findViewById(R.id.repoName)
        private val repoOwner: TextView = view.findViewById(R.id.repoOwner)
        private val starCount: TextView = view.findViewById(R.id.starCount)

        fun bind(item: RepoInfo){
            repoName.text = item.repoName
            repoOwner.text = "Owner: ${item.owner.repoOwner}"
            starCount.text = "Stars: *${item.repoStars}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.single_repo_in_list, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
